package com.santiagobole.payments.controller;

import com.santiagobole.payments.exceptions.PaymentNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;

/*
 * Traductor central de excepciones a respuestas HTTP.
 *
 * Vive en el paquete `controller` porque es parte de la capa web: sabe de
 * status codes y de formato de respuesta. Las excepciones (paquete
 * `exceptions`) no saben nada de HTTP; esta clase es la que hace el puente.
 *
 * @RestControllerAdvice:
 *   - Le dice a Spring: "esta clase da consejos (advice) a TODOS los
 *     @RestController de la aplicación". Al arrancar, Spring la detecta
 *     (igual que detecta @Service o @RestController) y la registra.
 *   - Cuando un método de cualquier controller termina lanzando una
 *     excepción (aunque la haya lanzado el service), Spring la atrapa
 *     antes de responder y busca acá un método que la sepa manejar.
 *   - Si encuentra uno, usa lo que ese método devuelve como respuesta.
 *     Si no encuentra ninguno, sigue el comportamiento por defecto (500).
 *   - Es "Rest" porque, como en @RestController, lo que devolvés se
 *     serializa a JSON como body de la respuesta.
 */
@RestControllerAdvice
public class ApiExceptionHandler {

    /*
     * @ExceptionHandler(PaymentNotFoundException.class):
     *   "Este método se encarga de PaymentNotFoundException".
     *   Spring le pasa como parámetro la excepción que se lanzó, así que
     *   tenemos acceso a su mensaje y a sus datos (getPaymentId()).
     *
     * Devuelve ProblemDetail: clase de Spring que implementa el estándar
     * Problem Details (RFC 9457), el formato de error que definimos
     * en el spec: type, title, status, detail.
     * Al devolver un ProblemDetail, Spring:
     *   - usa su `status` como status HTTP de la respuesta (acá, 404),
     *   - manda el header Content-Type: application/problem+json,
     *   - completa `instance` con la ruta pedida si no la fijamos.
     */
    @ExceptionHandler(PaymentNotFoundException.class)
    public ProblemDetail handlePaymentNotFound(PaymentNotFoundException ex) {

        // Crea el problema con el status y el detalle. `detail` es la
        // explicación de ESTE caso puntual: el mensaje que armamos en el
        // constructor de la excepción ("Payment not found: <id>").
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                ex.getMessage()
        );

        // `type`: identificador estable del TIPO de error. Los clientes
        // pueden programar contra él (if type == "/problems/not-found").
        // Es un URI; por ahora relativo, como en el spec.
        problem.setType(URI.create("/problems/not-found"));

        // `title`: resumen corto y legible del tipo de error. Es el mismo
        // para todos los casos de este tipo; lo que varía es `detail`.
        problem.setTitle("Recurso no encontrado");

        return problem;
    }
}
