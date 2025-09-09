/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal.nonogram.solver.domain.nonogram;

import lombok.RequiredArgsConstructor;
import personal.nonogram.solver.domain.utils.Dimension;
import static personal.nonogram.solver.domain.utils.DimensionOperators.Compare;

/**
 *
 * @author German Guerrero at CLEZ
 */
@RequiredArgsConstructor
public class BaseNonogram implements Nonogram {

    private final Dimension dimension;    
    private NonogramState state;
    

    @Override
    public Dimension dimension() {
        return dimension;
    }
    
    @Override
    public NonogramState state() {
        return state;
    }

    @Override
    public NonogramState state(NonogramState state) {
        if (dimension.operate(Compare(state.dimension())) != 0) 
                throw new IllegalArgumentException(String.format("Bad dimension in state. Expected %s, got %s", this.dimension, state.dimension()));
        return this.state = state;
    }
    
}
