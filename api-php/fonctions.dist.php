<?php
// Renommer ce fichier en fonctions.php et remplir les valeurs reelles.
// fonctions.php est gitignore et ne sera jamais commit.

function connexionPDO() {
    $login   = 'CHANGE_ME';
    $mdp     = 'CHANGE_ME';
    $bd      = 'CHANGE_ME';
    $serveur = 'localhost';

    try {
        $conn = new PDO("mysql:host=$serveur;dbname=$bd", $login, $mdp);
        return $conn;
    } catch (PDOException $e) {
        print 'Erreur de connexion PDO';
        die();
    }
}
