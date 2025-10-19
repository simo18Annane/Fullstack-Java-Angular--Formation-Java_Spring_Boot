package com.formation.produits;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.formation.produits.entities.Categorie;
import com.formation.produits.entities.Produit;
import com.formation.produits.repos.ProduitRepository;

@SpringBootTest
class ProduitsApplicationTests {

	@Autowired
	private ProduitRepository produitRepository; //IoC, Injection de dépendance => on, demande à spring de nous injecter dans notre variable un objet qui implemente l'interface ProduitRepository

	@Test
	public void testCreateProduit() {
		Produit prod = new Produit("PC Dell", 2200.500, new Date());
		produitRepository.save(prod);
		/*Produit prod1 = new Produit("PC HP", 1500.29, new Date());
		produitRepository.save(prod1);*/
	}

	@Test
	public void testFindProduit() {
		Produit p = produitRepository.findById(1L).get();
		System.out.println(p); //appelle la methode toString du produit
	}

	@Test
	public void testUpdateProduit() {
		Produit p = produitRepository.findById(1L).get();
		p.setPrixProduit(2000.0);
		produitRepository.save(p);
	}

	@Test
	public void testDeleteProduit() {
		produitRepository.deleteById(1L);
	}

	@Test
	public void testFindAllProduits() {
		List<Produit> prods = produitRepository.findAll();
		for (Produit p:prods) {
			System.out.println(p);
		}
	}

	@Test
	public void testFindProduitByNom() {
		List<Produit> prods = produitRepository.findByNomProduit("PC HP");
		for (Produit p:prods) {
			System.out.println(p);
		}
	}

	@Test
	public void testFindProduitByNomContains() {
		List<Produit> prods = produitRepository.findByNomProduitContains("P");
		for (Produit p:prods) {
			System.out.println(p);
		}
	}

	@Test
	public void testFindByNomPrix() {
		List<Produit> prods = produitRepository.findByNomPrix("PC HP", 1000.0);
		for (Produit p:prods) {
			System.out.println(p);
		}
	}

	@Test
	public void testFindByCategorie() {
		Categorie cat = new Categorie();
		cat.setIdCat(1L);

		List<Produit> prods = produitRepository.findByCategorie(cat);
		for (Produit p:prods) {
			System.out.println(p);
		}
	}

	@Test
	public void testFindByCategorieIdCat() {
		List<Produit> prods = produitRepository.findByCategorieIdCat(1L);
		for (Produit p:prods) {
			System.out.println(p);
		}
	}

	@Test
	public void testFindByOrderByNomProduitAsc() {
		List<Produit> prods = produitRepository.findByOrderByNomProduitAsc();
		for (Produit p:prods) {
			System.out.println(p);
		}
	}

	@Test
	public void testTrierProduitsNomsPrix() {
		List<Produit> prods = produitRepository.trierProduitsNomsPrix();
		for (Produit p:prods) {
			System.out.println(p);
		}
	}

}
