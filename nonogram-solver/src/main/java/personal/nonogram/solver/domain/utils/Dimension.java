/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal.nonogram.solver.domain.utils;

import lombok.RequiredArgsConstructor;
import personal.nonogram.solver.domain.operator.Operable;

/**
 *
 * @author German Guerrero at CLEZ
 */
@RequiredArgsConstructor
public class Dimension implements Operable<Dimension>{
    private final int width;    
    private final int heigh;
    
    public int width() { return width; }    
    public int heigh() { return heigh; }


}
