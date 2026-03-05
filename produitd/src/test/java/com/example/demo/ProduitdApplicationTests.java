package com.example.demo;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.entities.Categorie;
import com.example.demo.entities.Produits;
import com.example.demo.repository.ProduitsRepository;

@SpringBootTest
class ProduitdApplicationTests {

	@Autowired
	private ProduitsRepository produitsRepository;
	
	@Test
	public void testCreateProduits() {
		Produits prod = new Produits("PC Asus", 2200.500, new Date());
		produitsRepository.save(prod);
	}
	
	@Test
	public void testFindProduits() {
		Produits p = produitsRepository.findById(1L).get();
		System.out.println(p);
	}
	
	@Test
	public void updateProduits() {
		Produits p = produitsRepository.findById(1L).get();
		p.setPrixProduit(2000.0);
		produitsRepository.save(p);
		System.out.println(p);
	}
	
	@Test
	public void deleteProduits() {
		produitsRepository.deleteById(1L);
	}
	
	@Test
	public void findAllProduits() {
		List<Produits> prods = produitsRepository.findAll();
		
		for (Produits p:prods) {
			System.out.println(p);
		}
	}
	
	@Test
	public void testFindProduitsByNom() {
		List<Produits> prods = (List<Produits>) produitsRepository.findByNomProduit("PS 4");
		for (Produits p:prods) {
			System.out.println(p);
		}
	}
	
	@Test
	public void testFindProduitsByNomContains() {
		List<Produits> prods = (List<Produits>) produitsRepository.findByNomProduitContains("P");
		for (Produits p:prods) {
			System.out.println(p);
		}
	}
	
	@Test
	public void testFindByNomPrix() {
	    List<Produits> prods = produitsRepository.findByNomPrix("PS 4", 1000.0);

	    for (Produits p : prods) {
	        System.out.println(p);
	    }
	}

	
	@Test
	public void testFindByCategorie() {
	    Categorie cat = new Categorie();
	    cat.setIdCat(1L);
	    
	    List<Produits> prods = produitsRepository.findByCategorie(cat);
	    for (Produits p : prods) {
	        System.out.println(p);
	    }
	}
	
	@Test
	public void findByCategorieIdCat() {
	   
	    List<Produits> prods = produitsRepository.findByCategorieIdCat(1L);
	    for (Produits p : prods) {
	        System.out.println(p);
	    }
	}

	@Test
	public void testFindByOrderByNomProduitAsc() {
	   
	    List<Produits> prods = produitsRepository.findByOrderByNomProduitAsc();
	    for (Produits p : prods) {
	        System.out.println(p);
	    }
	}
	
	@Test
	public void testTrierProduitsNomsPrix() {
	   
	    List<Produits> prods = produitsRepository.trierProduitsNomsPrix();
	    for (Produits p : prods) {
	        System.out.println(p);
	    }
	}

}
