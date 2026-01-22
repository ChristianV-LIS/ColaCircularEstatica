/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.colacircularestaticamvc;

import com.mycompany.colacircularestaticamvc.controller.ColaController;
import com.mycompany.colacircularestaticamvc.model.ColaModel;
import com.mycompany.colacircularestaticamvc.view.ColaView;

/**
 *
 * @author jgomez
 */
public class ColaCircularEstaticaMVC {

    public static void main(String[] args) {
        ColaView vista = new ColaView();
        ColaController controller = new ColaController(vista);
        controller.menuTamañoCola();
    }
}
