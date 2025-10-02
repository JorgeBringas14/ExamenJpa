/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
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
public class prueba2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ISuperHeroeDAO dao = new SuperHeroeDAO();

        SuperHeroe spiderman = new SuperHeroe("Spiderman", Universo.MARVEL,
                new IdentidadSecreta("Peter Parker", "New York", "Fotografo"),
                "Con gran poder conlleva una gran resposabilidad");

        SuperHeroe batman = new SuperHeroe("Batman", Universo.DC,
                new IdentidadSecreta("Bruce Wayne", "Gotham", "Empresario"),
                "Soy la venganza");

        SuperHeroe goku = new SuperHeroe("Goku", Universo.INDEPENDIENTE,
                new IdentidadSecreta("Kakaroto", "Planeta Tierra", "Guerrero"),
                "!Kamehameha");
        
        dao.insertar(spiderman);
        dao.insertar(batman);
        dao.insertar(goku);
        
        System.out.println("Lista superheroes");
        dao.listar().forEach(h -> System.out.println(h.getId()+"-"+ h.getNombre()+"-"+h.getUniverso()));
        
        System.out.println("Actualizar");
        SuperHeroe batmanBd=dao.buscar(batman.getId());
        System.out.println("L");
        batmanBd.getIdentidadSecreta().setCiudad("Ciudad gOTICA");
        dao.actualizar(batmanBd);
        
        System.out.println("Listar despues del cambio");
        dao.listar().forEach(h ->System.out.println(h.getId()+"-"+ h.getNombre()+"-"+h.getUniverso()));
        
        dao.eliminar(spiderman.getId());
        System.out.println("Listar despues del cambio");
        dao.listar().forEach(h ->System.out.println(h.getId()+"-"+ h.getNombre()+"-"+h.getUniverso()));
    }
    
}
