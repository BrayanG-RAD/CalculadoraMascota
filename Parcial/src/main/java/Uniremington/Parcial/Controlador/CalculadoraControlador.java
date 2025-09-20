package Uniremington.Parcial.Controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import Uniremington.Parcial.Modelo.Calculadora;
import Uniremington.Parcial.Vista.Mascota;

@Controller
public class CalculadoraControlador {
    @Autowired Mascota mascota;
    @Autowired Calculadora calculadora;

    @GetMapping("/Inicio")
    public String Mostrar(Model model){
        model.addAttribute("Mascota", mascota.pintarNormal());
        return "Inicio";
    }


    @PostMapping("/operar")
    public String Calcular(
    @RequestParam double numero1,
    @RequestParam double numero2,
    @RequestParam String operacion, Model model){
        
        double resultado = 0;

        switch (operacion) {
            case "suma":
                resultado = calculadora.suma(numero1, numero2);
                break;
            case "resta":
                resultado = calculadora.resta(numero1, numero2);
                break;
            case "multi":
                resultado = calculadora.multiplicacion(numero1, numero2);
                break;
            case "div":
                if (numero2 != 0) {
                    resultado = calculadora.division(numero1, numero2);
                } else {
                    model.addAttribute("Resultado", "No se puede dividir entre cero");
                    model.addAttribute("Mascota", mascota.pintarTriste());
                    return "Inicio";
                }
                break;
        }
        model.addAttribute("Mascota", mascota.pintarFeliz());
        model.addAttribute("Resultado", "El resultado de tu operación es: " + resultado);


        return "Inicio";
    }

    @GetMapping("/Saludo")
    public String Saludar(Model model){


        String mensaje = "HOLAAAAAAAAA MI AMIGOOOOooo... ¿¡como era que te llamabas!?";

        model.addAttribute("Resultado", mensaje);
        model.addAttribute("Mascota", mascota.pintarSorprendido());
        return "Inicio";
    }

    @GetMapping("/Bailar")
    public String Bailar(Model model){

        String mensaje = "Yo no se bailar... ¿¡me enseñas!?";
        model.addAttribute("Resultado", mensaje);
        model.addAttribute("Mascota", mascota.pintarGuiño());
        return "Inicio";
    }

}
