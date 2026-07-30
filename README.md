# 📇 Gestionnaire de Contacts avec Formulaire

**TP 03** - Application web de gestion de contacts (CRUD) avec JSP/Servlet

## 📋 Contenu du projet

- **Contact.java** : Classe modèle avec getters/setters
- **ContactServlet.java** : Servlet gérant les actions CRUD
- **style.css** : CSS moderne et responsive
- **web.xml** : Configuration du serveur Tomcat

## ✨ Fonctionnalités implémentées

✅ **Créer** - Ajouter un nouveau contact via formulaire  
✅ **Lire** - Afficher tous les contacts en tableau HTML  
✅ **Mettre à jour** - Édition des contacts  
✅ **Supprimer** - Suppression avec confirmation  
✅ **Stockage en session** - Persistance pendant la session  
✅ **UTF-8** - Support des accents (Ibrahima, Aïssatou...)  
✅ **Validation** - Tous les champs obligatoires  
✅ **BONUS** - Recherche par nom/prénom  

## 🚀 Installation et setup

### Prérequis

- Java JDK 8+
- Apache Tomcat 9.0+
- Eclipse IDE ou NetBeans (recommandé)

### Étapes d'installation

#### 1️⃣ Créer un projet Dynamic Web Project

```bash
# Dans Eclipse:
File → New → Dynamic Web Project
```

- Nom du projet: `contact-manager`
- Target runtime: Apache Tomcat v9.0

#### 2️⃣ Placer les fichiers

```
contact-manager/
├── src/
│   ├── Contact.java
│   └── ContactServlet.java
├── WebContent/
│   ├── css/
│   │   └── style.css
│   └── WEB-INF/
│       └── web.xml
├── .gitignore
└── README.md
```

#### 3️⃣ Compiler et déployer

- Click droit sur le projet → Run as → Run on Server
- Tomcat 9.0 s'ouvre automatiquement

#### 4️⃣ Accéder à l'appli

```
http://localhost:8080/contact-manager/contacts
```

## 💻 Utilisation

### Afficher la liste des contacts
```
GET /contacts?action=liste
```

### Ajouter un contact
```
GET /contacts?action=ajouter
POST /contacts (avec form data)
```

### Supprimer un contact
```
GET /contacts?action=supprimer&id=1
```

### Rechercher (BONUS)
```
GET /contacts?action=liste&recherche=Ali
```

## 🌍 Mise en ligne sur GitHub

### **ÉTAPE 1: Créer un compte GitHub**

1. Aller sur [github.com](https://github.com)
2. S'inscrire avec un email étudiant
3. Vérifier l'email

### **ÉTAPE 2: Créer un repository**

1. Click sur **"+"** (en haut à droite)
2. Sélectionner **"New repository"**
3. Remplir:
   - **Repository name**: `tp03-contact-manager`
   - **Description**: `TP 03 - Application de Gestion de Contacts`
   - **Visibility**: `Public` (pour que le prof puisse voir)
   - **Initialize with**: `Add a README file`
   
4. Click **"Create repository"**

### **ÉTAPE 3: Installer Git en local**

**Windows**:
```bash
# Télécharger depuis https://git-scm.com
# Installer avec les paramètres par défaut
```

**Mac/Linux**:
```bash
# macOS
brew install git

# Linux (Ubuntu/Debian)
sudo apt-get install git
```

### **ÉTAPE 4: Configurer Git (1ère fois seulement)**

```bash
git config --global user.name "Ton Nom"
git config --global user.email "ton.email@gmail.com"
```

### **ÉTAPE 5: Envoyer le code sur GitHub**

**Option A: Via ligne de commande (Recommandé)**

```bash
# 1. Aller dans le dossier du projet
cd C:\path\to\contact-manager

# 2. Initialiser Git
git init

# 3. Ajouter tous les fichiers
git add .

# 4. Faire le premier commit
git commit -m "feat: TP 03 - Application de Gestion de Contacts"

# 5. Ajouter le repository distant
git remote add origin https://github.com/TONNOM/tp03-contact-manager.git

# 6. Pousser le code
git branch -M main
git push -u origin main
```

**Option B: Via GitHub Desktop (Plus facile)**

1. Télécharger [GitHub Desktop](https://desktop.github.com)
2. Sign in avec ton compte GitHub
3. Click "File" → "Clone Repository"
4. Sélectionner ton repo `tp03-contact-manager`
5. Placer les fichiers dans le dossier cloné
6. Click "Publish branch"
7. Commit et Push les changements

### **ÉTAPE 6: Envoyer le lien au prof**

Copier l'URL HTTPS et envoyer au prof:
```
https://github.com/TONNOM/tp03-contact-manager
```

## ✅ Checklist avant soumission

- [ ] Tous les fichiers Java compilent
- [ ] Le servlet répond sur `http://localhost:8080/contact-manager/contacts`
- [ ] UTF-8 fonctionne (test: "Ibrahima", "Aïssatou")
- [ ] Validation des champs (test: envoyer un formulaire vide)
- [ ] Suppression fonctionne
- [ ] CSS appliqué correctement
- [ ] `.gitignore` présent
- [ ] README.md complet
- [ ] Repository public sur GitHub
- [ ] Lien envoyé au prof

## 📞 Support

**Erreur "404 - Ressource not found"?**
→ Vérifier que l'URL est `/contact-manager/contacts` et pas `/contacts`

**Contacts disparaissent au rafraîchissement?**
→ Normal! Ils sont stockés en session. Redémarrer le serveur les efface.

## 📄 Licence

Projet étudiant TP 03 - 2024
