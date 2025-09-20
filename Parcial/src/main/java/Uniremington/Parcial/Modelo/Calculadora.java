package Uniremington.Parcial.Modelo;

import org.springframework.stereotype.Service;

@Service
public class Calculadora {
    public Double suma(Double numero1, Double numero2){
        return numero1 + numero2;
    }

    public Double resta(Double numero1, Double numero2){
        return numero1 - numero2;
    }
    
    public Double multiplicacion(Double numero1, Double numero2){
        return numero1 * numero2;
    }
    
    public Double division(Double numero1, Double numero2){
        if(numero2 == 0.0){
            return 0.0;
        }
        return numero1 / numero2;
    }
}
