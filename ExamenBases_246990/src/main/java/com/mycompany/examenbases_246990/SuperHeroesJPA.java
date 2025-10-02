/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.examenbases_246990;

import DAO.ISuperHeroeDAO;
import DAO.SuperHeroeDAO;
import Entity.IdentidadSecreta;
import Entity.SuperHeroe;
import Entity.Universo;

/**
 *
 * @author jorge
 */
public class SuperHeroesJPA {

    public static void main(String[] args) {
        ISuperHeroeDAO dao=new SuperHeroeDAO();
        
        SuperHeroe spiderman=new SuperHeroe("Spiderman",Universo.MARVEL,
                new IdentidadSecreta("Peter Parker","New York","Fotografo"),
                "Con gran poder conlleva una gran resposabilidad");
        
        SuperHeroe batman = new SuperHeroe("Batman", Universo.DC,
                new IdentidadSecreta("Bruce Wayne", "Gotham", "Empresario"),
                "Soy la venganza");
        
        SuperHeroe goku = new SuperHeroe("Goku", Universo.INDEPENDIENTE,
                new IdentidadSecreta("Kakaroto", "Planeta Tierra", "Guerrero"),
                "!Kamehameha");
        
    }
}
