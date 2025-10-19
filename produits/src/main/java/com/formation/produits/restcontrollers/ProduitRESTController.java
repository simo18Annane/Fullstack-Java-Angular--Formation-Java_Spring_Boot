package com.formation.produits.restcontrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.formation.produits.entities.Produit;
import com.formation.produits.service.ProduitService;

@RestController
@RequestMapping("/api") //pour accéder au méthode de cette classe, il faut utiliser cet url : ......./api
@CrossOrigin
public class ProduitRESTController {

    @Autowired
    ProduitService produitService;

    @RequestMapping(path="all", method = RequestMethod.GET) //path c'est la meme chose que value
    public List<Produit> getAllProduits() {
        return produitService.getAllProduits();
    }

    @RequestMapping(value="/getbyid/{id}", method = RequestMethod.GET) //pour appeler ce webservice, je dois utiliser l'url : ........./api/{id}
    //@GetMapping("/getbyid/{id}")
    public Produit getProduitById(@PathVariable("id") Long id) {
        return produitService.getProduit(id);
    }

    @RequestMapping(path = "/addprod", method = RequestMethod.POST) //@PostMapping("/addprod")
    @PreAuthorize("hasAuthority('ADMIN')") //on peut faire cela aussi au niveau des méthodes
    public Produit createProduit(@RequestBody Produit produit) {
        return produitService.saveProduit(produit);
    }

    @RequestMapping(path = "/updateprod", method = RequestMethod.PUT) //@PutMapping
    public Produit updateProduit(@RequestBody Produit produit) {
        return produitService.updateProduit(produit);
    }

    @RequestMapping(value="/delprod/{id}", method = RequestMethod.DELETE) //@DeleteMapping
    public void deleteProduit(@PathVariable("id") Long id) {
        produitService.deleteProduitById(id);
    }

    @RequestMapping(value="/prodscat/{idCat}", method = RequestMethod.GET)
    public List<Produit> getProduitsByCatId(@PathVariable("idCat") Long idCat) {
        return produitService.findByCategorieIdCat(idCat);
    }

    @RequestMapping(value="/prodsByName/{nom}", method = RequestMethod.GET)
    public List<Produit> findByNomProduitContains(@PathVariable("nom") String nom) {
        return produitService.findByNomProduitContains(nom);
    }

}
