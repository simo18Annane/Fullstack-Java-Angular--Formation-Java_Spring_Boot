package com.formation.produits.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.formation.produits.entities.Categorie;
import com.formation.produits.entities.Produit;

@RepositoryRestResource(path = "rest") //l'url pour accéder est : ....../rest/
public interface ProduitRepository extends JpaRepository<Produit, Long> {

    List<Produit> findByNomProduit(String nom);
    List<Produit> findByNomProduitContains(String nom); //chercher les produits dont le nom contient "nom"

    /*@Query("select p from Produit p where p.nomProduit like %?1 and p.prixProduit > ?2") //Produit c'est pas la table de la bdd, c'est l'entité => on manipule pas les tables, on manipule les entités
    List<Produit> findByNomPrix(String nom, Double prix);*/

    @Query("select p from Produit p where p.nomProduit like %:nom and p.prixProduit > :prix")
    List<Produit> findByNomPrix(@Param("nom") String nom, @Param("prix") Double prix);

    @Query("select p from Produit p where p.categorie = ?1")
    List<Produit> findByCategorie(Categorie categorie);

    List<Produit> findByCategorieIdCat(Long id);

    List<Produit> findByOrderByNomProduitAsc(); //Desc

    @Query("select p from Produit p order by p.nomProduit ASC, p.prixProduit DESC")
    List<Produit> trierProduitsNomsPrix();

}
