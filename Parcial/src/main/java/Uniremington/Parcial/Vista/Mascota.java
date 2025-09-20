package Uniremington.Parcial.Vista;

import org.springframework.stereotype.Service;

@Service
public class Mascota {
    private String orejas = "( \\_/ )";
    private String patas  = "(\"\")_(\"\")";

   
    private String caraNormal   = "(=o.o=)";
    private String caraFeliz    = "(=^.^=)";
    private String caraTriste   = "(=T.T=)";
    private String caraGuiño    = "(=^_~ =)";
    private String caraSorprend = "(=O.O=)";

    public String pintarNormal() {
        return orejas + "<br>" + caraNormal + "<br>" + patas;
    }

    public String pintarFeliz() {
        return orejas + "<br>" + caraFeliz + "<br>" + patas;
    }

    public String pintarTriste() {
        return orejas + "<br>" + caraTriste + "<br>" + patas;
    }

    public String pintarSorprendido() {
        return orejas + "<br>" + caraSorprend + "<br>" + patas;
    }

    public String pintarGuiño() {
        return orejas + "<br>" + caraGuiño + "<br>" + patas;
    }
}
