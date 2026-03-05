package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entities.Categorie;
import com.example.demo.entities.Produits;
import com.example.demo.repository.ProduitsRepository;

@Service
public class ProduitServiceImpl implements ProduitService {

    @Autowired
    ProduitsRepository produitsRepository;

    public ProduitServiceImpl(ProduitsRepository produitsRepository) {
		super();
		this.produitsRepository = produitsRepository;
	}

	@Override
    public Produits saveProduit(Produits p) {
        return produitsRepository.save(p);
    }

    @Override
    public Produits updateProduit(Produits p) {
        return produitsRepository.save(p);
    }

    @Override
    public void deleteProduit(Produits p) {
        produitsRepository.delete(p);
    }

    @Override
    public void deleteProduitById(Long id) {
        produitsRepository.deleteById(id);
    }

    @Override
    public Produits getProduit(Long id) {
        return produitsRepository.findById(id).orElse(null);
    }

    @Override
    public List<Produits> getAllProduits() {
        return produitsRepository.findAll();
    }
    
    @Override
    public List<Produits> findByNomProduit(String nom) {
        return produitsRepository.findByNomProduit(nom);
    }
    
    @Override
    public List<Produits> findByNomProduitContains(String nom) {
        return produitsRepository.findByNomProduitContains(nom);
    }
    
    @Override
    public List<Produits> findByNomPrix(String nom, Double prix) {
        return null;
    }
    
    @Override
    public List<Produits> findByCategorie(Categorie categorie) {
        return produitsRepository.findByCategorie(categorie);
    }
    
    @Override
    public List<Produits> findByCategorieIdCat(Long id) {
        return produitsRepository.findByCategorieIdCat(id);
    }
    
    @Override
    public List<Produits> findByOrderByNomProduitAsc() {
        return produitsRepository.findByOrderByNomProduitAsc();
    }
    @Override
    public List<Produits> trierProduitsNomsPrix() {
        return produitsRepository.trierProduitsNomsPrix();
    }
}












