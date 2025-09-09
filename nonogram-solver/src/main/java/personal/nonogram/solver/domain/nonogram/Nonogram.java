package personal.nonogram.solver.domain.nonogram;

import personal.nonogram.solver.domain.operator.Operable;
import personal.nonogram.solver.domain.utils.Dimension;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

/**
 *
 * @author German Guerrero at CLEZ
 */
public interface Nonogram extends Operable<Nonogram> {
    Dimension dimension();    
    NonogramState state();
    NonogramState state(NonogramState state);
}
