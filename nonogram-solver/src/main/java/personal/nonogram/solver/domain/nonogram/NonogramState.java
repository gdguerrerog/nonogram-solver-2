/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package personal.nonogram.solver.domain.nonogram;

import personal.nonogram.solver.domain.operator.Operable;
import personal.nonogram.solver.domain.utils.Dimension;
import personal.nonogram.solver.domain.utils.Location;

/**
 *
 * @author German Guerrero at CLEZ
 */
public interface NonogramState extends Operable<NonogramState> {
    CellState get(Location l);    
    NonogramState set(Location l, CellState state);

    Dimension dimension();
    
    
}
