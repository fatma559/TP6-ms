package com.exemple.calcul.controller;

import com.exemple.calcul.model.Resultat;
import com.exemple.calcul.service.Calculatrice;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RefreshScope // TP5 : la limite est relue apres un POST /actuator/refresh
@RequestMapping("/calcul")
public class CalculController {

    // Port de cette instance, lu dans application.properties
    @Value("${server.port}")
    private int port;

    // Valeur absolue maximale des operandes, lue dans le depot de configuration (TP5)
    @Value("${calcul.max-operande}")
    private int maxOperande;

    private final Calculatrice calculService;

    public CalculController(Calculatrice calculService) {
        this.calculService = calculService;
    }

    // Retourne une reponse 400 si a ou b depasse la limite, null sinon
    private ResponseEntity<String> verifierLimite(int a, int b) {
        if (Math.abs(a) > maxOperande || Math.abs(b) > maxOperande) {
            return ResponseEntity.badRequest()
                    .body("Erreur : operande hors limite (max " + maxOperande + ")");
        }
        return null;
    }

    // ---- Texte brut ----
    @GetMapping(value = "/somme", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> somme(@RequestParam("a") int a,
                                        @RequestParam("b") int b) {
        ResponseEntity<String> erreur = verifierLimite(a, b); // TP5
        if (erreur != null) return erreur;                    // TP5
        System.out.println("[calcul-service:" + port + "] somme " + a + "+" + b);
        return ResponseEntity.ok(String.valueOf(calculService.somme(a, b)));
    }

    @GetMapping(value = "/soustraction", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> soustraction(@RequestParam("a") int a,
                                               @RequestParam("b") int b) {
        ResponseEntity<String> erreur = verifierLimite(a, b); // TP5
        if (erreur != null) return erreur;                    // TP5
        System.out.println("[calcul-service:" + port + "] soustraction " + a + "-" + b);
        return ResponseEntity.ok(String.valueOf(calculService.soustraction(a, b)));
    }

    @GetMapping(value = "/produit", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> produit(@RequestParam("a") int a,
                                          @RequestParam("b") int b) {
        ResponseEntity<String> erreur = verifierLimite(a, b); // TP5
        if (erreur != null) return erreur;                    // TP5
        System.out.println("[calcul-service:" + port + "] produit " + a + "*" + b);
        return ResponseEntity.ok(String.valueOf(calculService.produit(a, b)));
    }

    @GetMapping(value = "/division", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> division(@RequestParam("a") int a,
                                           @RequestParam("b") int b) {
        ResponseEntity<String> erreur = verifierLimite(a, b); // TP5
        if (erreur != null) return erreur;                    // TP5
        System.out.println("[calcul-service:" + port + "] division " + a + "/" + b);
        if (b == 0) {
            return ResponseEntity.badRequest()
                    .body("Erreur : division par 0 impossible");
        }
        return ResponseEntity.ok(String.valueOf(calculService.division(a, b)));
    }

    // ---- @PathVariable (D.4) ----
    @GetMapping(value = "/produit/{a}/{b}", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> produitChemin(@PathVariable("a") int a,
                                                @PathVariable("b") int b) {
        System.out.println("[calcul-service:" + port + "] produit " + a + "*" + b);
        return ResponseEntity.ok(String.valueOf(calculService.produit(a, b)));
    }

    // ---- JSON (E.2) ----
    @GetMapping("/somme/detail")
    public Resultat sommeDetail(@RequestParam("a") int a,
                                @RequestParam("b") int b) {
        return new Resultat("somme", a, b, calculService.somme(a, b));
    }

    // ---- Exercice E.4 ----
    @GetMapping("/division/detail")
    public ResponseEntity<Resultat> divisionDetail(@RequestParam("a") int a,
                                                   @RequestParam("b") int b) {
        if (b == 0) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(
                new Resultat("division", a, b, calculService.division(a, b)));
    }
}
