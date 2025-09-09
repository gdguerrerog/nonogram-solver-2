/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal.nonogram.solver.domain.nonogram;

import personal.nonogram.solver.domain.utils.Dimension;

/**
 *
 * @author German Guerrero at CLEZ
 */
public abstract class NonogramStateOperators {
    public static NonogramState EMPTY(Dimension dimension) {
        return new BaseNonogramState(dimension);
    }
    
}
