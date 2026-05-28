<?php
include "fonctions.php";

$libelleDepartement = $_GET['libelledepartement'];
try {
    $cnx = connexionPDO();
    $req = $cnx->prepare("SELECT * FROM PRATICIEN JOIN DEPARTEMENT ON PRATICIEN.DEP_NUM = DEPARTEMENT.DEP_NUM WHERE :libelledepartement = DEP_LIBELLE");
	$req->bindValue(':libelledepartement', $libelleDepartement, PDO::PARAM_STR);
    $req->execute();
    $resultat = $req->fetchAll(PDO::FETCH_ASSOC);
	if ($resultat===false or empty($resultat))
		print(json_encode(null));
	else	
		print(json_encode($resultat));
} catch (PDOException $e) {
    print "Erreur !: " . $e->getMessage();
    die();
}
?>