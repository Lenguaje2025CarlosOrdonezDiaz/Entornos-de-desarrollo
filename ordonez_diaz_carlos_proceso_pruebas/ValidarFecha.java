public class ValidarFecha {

    public boolean esValida(int dia, int mes, int año) {

    if (año < 1950 || año > 2026) {

            return false;
        }

    if (mes < 1 || mes > 12) {

            return false;
        }

        int diasMax;
        
    if (mes == 2) {

        if (año % 4 == 0) {

                diasMax = 29;

            } else {

                diasMax = 28;

            }
        } else if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {

            diasMax = 30;

        } else {

            diasMax = 31;
        }

    if (dia < 1 || dia > diasMax) {

            return false;
        }

    if (año == 2026) {

        if (mes > 4) {

              return false;
            }
        if (mes == 4 && dia > 20) {

                return false;
            }
        }

        return true;
    }
}
//// hola