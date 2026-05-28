<?php
include "fonctions.php";

try {
    $cnx = connexionPDO();
    $req = $cnx->prepare("SELECT DEP_LIBELLE FROM DEPARTEMENT ORDER BY DEP_LIBELLE");
    $req->execute();
    $resultat = $req->fetchAll(PDO::FETCH_ASSOC);
    
    if ($resultat===false)
		print(json_encode(null));
	else	
		print(json_encode($resultat));
} catch (PDOException $e) {
    print "Erreur !: " . $e->getMessage();
    die();
}
?>

