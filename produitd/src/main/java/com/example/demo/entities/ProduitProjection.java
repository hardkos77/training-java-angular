package com.example.demo.entities;

import org.springframework.data.rest.core.config.Projection;

@Projection(name = "nomProd", types = { Produits.class })
public interface ProduitProjection {
    public String getNomProd();

}
