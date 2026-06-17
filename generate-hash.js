const bcrypt = require('bcryptjs');

const password = 'admin123';
const saltRounds = 10;

bcrypt.hash(password, saltRounds, function(err, hash) {
    if (err) {
        console.error('Erreur:', err);
        return;
    }
    console.log('Mot de passe:', password);
    console.log('Hash BCrypt:', hash);
    
    // Vérifier
    bcrypt.compare(password, hash, function(err, result) {
        console.log('Vérification du hash:', result);
    });
});
