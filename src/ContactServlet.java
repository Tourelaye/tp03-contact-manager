import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/contacts")
public class ContactServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Initialiser la liste des contacts en session si elle n'existe pas
    private void initSession(HttpSession session) {
        if (session.getAttribute("contacts") == null) {
            session.setAttribute("contacts", new ArrayList<Contact>());
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // UTF-8 encoding
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession();
        initSession(session);

        String action = request.getParameter("action");
        if (action == null) {
            action = "liste";
        }

        switch (action) {
            case "liste":
                afficherListe(request, response, session);
                break;
            case "ajouter":
                afficherFormulaire(request, response);
                break;
            case "supprimer":
                supprimerContact(request, response, session);
                break;
            default:
                afficherListe(request, response, session);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // UTF-8 encoding
        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();
        initSession(session);

        // Récupérer les paramètres du formulaire
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String telephone = request.getParameter("telephone");
        String email = request.getParameter("email");

        // Validation simple
        if (nom == null || nom.trim().isEmpty() ||
            prenom == null || prenom.trim().isEmpty() ||
            telephone == null || telephone.trim().isEmpty() ||
            email == null || email.trim().isEmpty()) {
            
            request.setAttribute("erreur", "Tous les champs sont obligatoires!");
            afficherFormulaire(request, response);
            return;
        }

        // Créer et ajouter le contact
        Contact contact = new Contact(nom, prenom, telephone, email);
        @SuppressWarnings("unchecked")
        List<Contact> contacts = (List<Contact>) session.getAttribute("contacts");
        contacts.add(contact);

        // Rediriger vers la liste
        response.sendRedirect("contacts?action=liste");
    }

    // Afficher la liste de tous les contacts
    private void afficherListe(HttpServletRequest request, HttpServletResponse response,
            HttpSession session) throws IOException {
        
        response.setContentType("text/html; charset=UTF-8");
        
        @SuppressWarnings("unchecked")
        List<Contact> contacts = (List<Contact>) session.getAttribute("contacts");
        
        // Récupérer le paramètre de recherche (BONUS)
        String recherche = request.getParameter("recherche");
        List<Contact> contactsFiltres = contacts;
        
        if (recherche != null && !recherche.trim().isEmpty()) {
            contactsFiltres = new ArrayList<>();
            String rechercheLower = recherche.toLowerCase();
            for (Contact c : contacts) {
                if (c.getNom().toLowerCase().contains(rechercheLower) ||
                    c.getPrenom().toLowerCase().contains(rechercheLower)) {
                    contactsFiltres.add(c);
                }
            }
        }

        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html lang=\"fr\">\n");
        html.append("<head>\n");
        html.append("    <meta charset=\"UTF-8\">\n");
        html.append("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
        html.append("    <title>Gestionnaire de Contacts</title>\n");
        html.append("    <link rel=\"stylesheet\" href=\"css/style.css\">\n");
        html.append("</head>\n");
        html.append("<body>\n");
        
        html.append("<div class=\"container\">\n");
        html.append("    <div class=\"header\">\n");
        html.append("        <h1>📇 Gestionnaire de Contacts</h1>\n");
        html.append("        <a href=\"contacts?action=ajouter\" class=\"btn btn-primary\">+ Ajouter un contact</a>\n");
        html.append("    </div>\n");

        // Formulaire de recherche (BONUS)
        html.append("    <div class=\"search-box\">\n");
        html.append("        <form method=\"GET\" action=\"contacts\">\n");
        html.append("            <input type=\"hidden\" name=\"action\" value=\"liste\">\n");
        html.append("            <input type=\"text\" name=\"recherche\" placeholder=\"Rechercher par nom ou prénom...\" ");
        if (recherche != null) {
            html.append("value=\"").append(recherche).append("\"");
        }
        html.append(">\n");
        html.append("            <button type=\"submit\" class=\"btn btn-search\">🔍 Chercher</button>\n");
        html.append("        </form>\n");
        html.append("    </div>\n");

        if (contactsFiltres.isEmpty()) {
            html.append("    <div class=\"empty-state\">\n");
            html.append("        <p>Aucun contact trouvé. <a href=\"contacts?action=ajouter\">Ajouter le premier</a></p>\n");
            html.append("    </div>\n");
        } else {
            html.append("    <table class=\"contact-table\">\n");
            html.append("        <thead>\n");
            html.append("            <tr>\n");
            html.append("                <th>ID</th>\n");
            html.append("                <th>Nom</th>\n");
            html.append("                <th>Prénom</th>\n");
            html.append("                <th>Téléphone</th>\n");
            html.append("                <th>Email</th>\n");
            html.append("                <th>Actions</th>\n");
            html.append("            </tr>\n");
            html.append("        </thead>\n");
            html.append("        <tbody>\n");

            for (Contact c : contactsFiltres) {
                html.append("            <tr>\n");
                html.append("                <td>").append(c.getId()).append("</td>\n");
                html.append("                <td>").append(c.getNom()).append("</td>\n");
                html.append("                <td>").append(c.getPrenom()).append("</td>\n");
                html.append("                <td>").append(c.getTelephone()).append("</td>\n");
                html.append("                <td>").append(c.getEmail()).append("</td>\n");
                html.append("                <td>\n");
                html.append("                    <a href=\"contacts?action=supprimer&id=").append(c.getId())
                    .append("\" class=\"btn btn-delete\" onclick=\"return confirm('Êtes-vous sûr ?')\">🗑️ Supprimer</a>\n");
                html.append("                </td>\n");
                html.append("            </tr>\n");
            }

            html.append("        </tbody>\n");
            html.append("    </table>\n");
        }

        html.append("</div>\n");
        html.append("</body>\n");
        html.append("</html>\n");

        response.getWriter().write(html.toString());
    }

    // Afficher le formulaire d'ajout
    private void afficherFormulaire(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        
        response.setContentType("text/html; charset=UTF-8");
        
        String erreur = (String) request.getAttribute("erreur");
        
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html lang=\"fr\">\n");
        html.append("<head>\n");
        html.append("    <meta charset=\"UTF-8\">\n");
        html.append("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
        html.append("    <title>Ajouter un Contact</title>\n");
        html.append("    <link rel=\"stylesheet\" href=\"css/style.css\">\n");
        html.append("</head>\n");
        html.append("<body>\n");
        
        html.append("<div class=\"container\">\n");
        html.append("    <div class=\"form-header\">\n");
        html.append("        <h1>Ajouter un nouveau contact</h1>\n");
        html.append("        <a href=\"contacts?action=liste\" class=\"btn btn-secondary\">← Retour à la liste</a>\n");
        html.append("    </div>\n");

        if (erreur != null) {
            html.append("    <div class=\"alert alert-danger\">\n");
            html.append("        <strong>Erreur :</strong> ").append(erreur).append("\n");
            html.append("    </div>\n");
        }

        html.append("    <form method=\"POST\" action=\"contacts\" class=\"contact-form\">\n");
        html.append("        <div class=\"form-group\">\n");
        html.append("            <label for=\"nom\">Nom *</label>\n");
        html.append("            <input type=\"text\" id=\"nom\" name=\"nom\" required>\n");
        html.append("        </div>\n");
        
        html.append("        <div class=\"form-group\">\n");
        html.append("            <label for=\"prenom\">Prénom *</label>\n");
        html.append("            <input type=\"text\" id=\"prenom\" name=\"prenom\" required>\n");
        html.append("        </div>\n");
        
        html.append("        <div class=\"form-group\">\n");
        html.append("            <label for=\"telephone\">Téléphone *</label>\n");
        html.append("            <input type=\"tel\" id=\"telephone\" name=\"telephone\" required>\n");
        html.append("        </div>\n");
        
        html.append("        <div class=\"form-group\">\n");
        html.append("            <label for=\"email\">Email *</label>\n");
        html.append("            <input type=\"email\" id=\"email\" name=\"email\" required>\n");
        html.append("        </div>\n");
        
        html.append("        <button type=\"submit\" class=\"btn btn-primary\">✓ Ajouter le contact</button>\n");
        html.append("    </form>\n");
        html.append("</div>\n");
        html.append("</body>\n");
        html.append("</html>\n");

        response.getWriter().write(html.toString());
    }

    // Supprimer un contact
    private void supprimerContact(HttpServletRequest request, HttpServletResponse response,
            HttpSession session) throws IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            @SuppressWarnings("unchecked")
            List<Contact> contacts = (List<Contact>) session.getAttribute("contacts");
            
            contacts.removeIf(c -> c.getId() == id);
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }

        response.sendRedirect("contacts?action=liste");
    }
}
