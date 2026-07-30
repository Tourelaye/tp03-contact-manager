# 🚀 GUIDE RAPIDE GITHUB (5 MINUTES)

## ⚡ Les 3 commandements

1. **Créer le repo** sur GitHub
2. **Envoyer le code** via Git
3. **Partager le lien** au prof

---

## 🔧 ÉTAPES RAPIDES

### ÉTAPE 1: Prépare GitHub (2 min)

```
1. Aller sur github.com → Connexion/Inscription
2. Click "+" → "New repository"
3. Nom: tp03-contact-manager
4. Visibility: PUBLIC ⚠️ (IMPORTANT!)
5. Click "Create repository"
```

### ÉTAPE 2: Installez Git (2 min)

**Windows**: https://git-scm.com → Installer  
**Mac**: `brew install git`  
**Linux**: `sudo apt-get install git`

### ÉTAPE 3: Configurez Git (1 min - une seule fois)

```bash
git config --global user.name "Ton Nom"
git config --global user.email "ton.email@example.com"
```

### ÉTAPE 4: Envoyez le code (1 min)

```bash
# Va dans ton dossier du projet
cd C:\Users\YourName\Documents\contact-manager

# Initialise Git
git init

# Ajoute TOUS les fichiers
git add .

# Fais ton premier commit
git commit -m "TP 03 - Gestionnaire de Contacts"

# Ajoute l'adresse du repo (remplace le lien!)
git remote add origin https://github.com/TONNOM/tp03-contact-manager.git

# Envoie sur GitHub
git branch -M main
git push -u origin main
```

**C'est fait!** 🎉

---

## 📬 ENVOYER AU PROF

Copie ce lien et envoie-le au prof:
```
https://github.com/TONNOM/tp03-contact-manager
```

(Remplace `TONNOM` par ton username GitHub)

---

## ❓ ERREURS COURANTES

**"git: command not found"**
→ Git n'est pas installé, voir ÉTAPE 2

**"fatal: not a git repository"**
→ Fais `git init` d'abord

**"403 Permission denied"**
→ Vérifier que le repo est en PUBLIC

**"Veux-tu vraiment push?"**
→ Oui! Tape `git push -u origin main`

---

## 💾 PROCHAINES FOIS (plus rapide)

Après le premier push, pour envoyer des changements:

```bash
git add .
git commit -m "Mon message"
git push
```

Voilà! 🚀
