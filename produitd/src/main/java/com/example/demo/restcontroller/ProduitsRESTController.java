package com.example.demo.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Produits;
import com.example.demo.service.ProduitService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProduitsRESTController {

    @Autowired
    private ProduitService produitService;

    @GetMapping
    public List<Produits> getAllProduits() {
        return produitService.getAllProduits();
    }

    @GetMapping("/{id}")
    public Produits getProduitById(@PathVariable Long id) {
        return produitService.getProduit(id);
    }

    @PostMapping
    public Produits createProduits(@RequestBody Produits produits) {
        return produitService.saveProduit(produits);
    }

   @PutMapping("/{id}")
   public Produits updateProduits(@RequestBody Produits produits) {
       return produitService.updateProduit(produits);
   }

   @DeleteMapping("/{id}")
   public Produits deleteProduits(@RequestBody Produits produits) {
       return produitService.updateProduit(produits);
   }
    
    @GetMapping("/prodscat/{idCat}")
    public List <Produits> getProduitsByCatId(@PathVariable ("idCat") Long idCat) {
        return produitService.findByCategorieIdCat(idCat);
    }
}
