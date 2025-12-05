package Archivos;

public class CartaCotizacion {

    public static void imprimirCotizacion(
            String nombreCliente,
            String formaSuperficie,
            String parametros,
            double area,
            double perimetro,
            String alumno
    ) {

        // %s -> Sustituye variables en orden
        String cotizacion = String.format("""
            COTIZACIÓN DE INSTALACIÓN DE PISO

            Sr(a). %s,
            P r e s e n t e,

            Nos permitimos poner a su consideración las cantidades y precios unitarios, 
            así como los materiales a ocupar en la instalación del piso que usted amablemente nos solicitó. 
            Al final, podrá usted apreciar el importe total del costo de nuestro trabajo en respuesta a su solicitud.

            Forma de la superficie: %s
            Parámetro(s) de la superficie: %s
            Área de la superficie: %.2f m²
            Perímetro de la superficie: %.2f m

            MANO DE OBRA:
            Preparación Suelo: ...
            Instalación Piso: ...
            Instalación Zoclo: ...
            Sub-Total: ...

            MATERIAL:
            Piso: ...
            Zoclo: ...
            Adhesivo del Piso: ...
            Adhesivo del Zoclo: ...
            Emboquillador: ...
            Sub-Total: ...

            IMPORTE TOTAL: ...

            Cualquier modificación, observación o ajuste que desee que apliquemos, por favor, háganoslo saber y con gusto haremos las consideraciones pertinentes.

            Agradecemos de antemano el favor de la aprobación de esta cotización.

                           A T E N T A M E N T E,

            %s
            RESPONSABLE DEL PROYECTO.
            """, nombreCliente, formaSuperficie, parametros, area, perimetro, alumno);

        System.out.println(cotizacion);
    }

}
