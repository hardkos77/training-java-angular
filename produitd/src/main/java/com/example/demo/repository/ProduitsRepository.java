package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.example.demo.entities.Categorie;
import com.example.demo.entities.Produits;

@RepositoryRestResource(path = "rest")
public interface ProduitsRepository extends JpaRepository<Produits, Long> {

	List <Produits> findByNomProduit(String nom);
	List <Produits> findByNomProduitContains(String nom);
	
	/*@Query("select p from Produits p where p.nomProduit like %?1%	 and p.prixProduit > ?2")
	List<Produits> findByNomPrix(String nom, Double prix);*/
	
	@Query("select p from Produits p where p.nomProduit like %:nom and p.prixProduit > :prix")
	List<Produits> findByNomPrix (@Param("nom") String nom, @Param("prix") Double prix);

	@Query("select p from Produits p where p.categorie = ?1")
	List<Produits> findByCategorie(Categorie categorie);
	
	List<Produits> findByCategorieIdCat(Long id);
	
	List<Produits> findByOrderByNomProduitAsc();
	
	@Query("select p from Produits p order by p.nomProduit ASC, p.prixProduit DESC")
	List<Produits> trierProduitsNomsPrix();
}
