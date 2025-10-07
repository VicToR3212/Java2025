public class main {
    public static void main(String[] args) {

        //instancia de array de notas
        int Notas[] = {100, 100, 100, 0, 0,};




        // comparacion y  completados de notas
        if (Notas[1] < 60) {
            Notas[3] = 100;

        } else Notas[3] = Notas[1];
        int sum = Notas[0] + Notas[2];
        if (sum > 150) {
            Notas[4] = 95;
        } else Notas[4] = 70;

        //   sacar categoria del estudiante
        //HAY CONTADOR
        int Contador = 0;

        for (int i = 0; i < Notas.length; i++) {

            if (Notas[i] >= 60) {
                Contador++;

            }


        }
        // comparacion  de desempeño del  estudiante
        System.out.println("*********************************************************************************");

        if (Contador == 5) {
            System.out.println("¡Backend Sensei!");

        } else if (Contador != 0) {
            System.out.println("¡Sos un clon de frontend!");

        } else System.out.println("Sos un refactor en progreso.....");
        System.out.println("**********************************************************************************");

        // vlidacion de las mayor notas entre si
        int aux1 = 0, aux2 = 0, ban = 1, aux3 = Notas[1];
        //busqueda de disparidad del puntaje consecutivas de los examenes

        for (int i = 0; i < Notas.length; i++) {
            //validacion para no tener resultados negativos invierte las sumas en caso de  dar  numero negativo
            if (Notas[i] > aux3) {
                aux1 = Notas[i] - aux3;
                aux3 = Notas[i];
            } else if (Notas[i] < aux3) {
                aux1 = aux3 - Notas[i];
                aux3 = Notas[i];
            }

            if (aux2 <= aux1) {
                aux2 = aux1;
                ban = i;
            }


        }
        if (ban==0){
                ban+=1;
            System.out.println("este es la mayor  entre examenes con la diferencia de puntaje: " + aux2+
                    " y en los examenes con mayor disparida es entre el exmane "+ ban +"y"+2);

        }else  if (ban==4 ){
            ban+=1;
            System.out.println(" este es la mayor  entre examenes con la diferencia de puntaje: " + aux2+
                    " y en los examenes con mayor disparida es entre el examen "+ban+" y "+4);


        }else {
            System.out.println(" valor de b" + ban);
            int posi = ban - 1;
            System.out.println(" este es la mayor  entre examenes con la diferencia de puntaje:" + aux2 +
                    " y en los examenes con mayor disparida es entre el examen " + ban + " y " + posi);
        }

        System.out.println("**********************************************************************************");

        System.out.println("+++++++++lista desordenad+++++++++++++");
        System.out.println("*********************");
        for (int i = 0; i < Notas.length; i++) {
            System.out.println(Notas[i]);
        }
        System.out.println("+++++++++lista desordenad+++++++++++++");
        System.out.println("***********************");

        int aux = Notas[0];
        for (int i = 0; i < Notas.length; i++) {

            if (aux > Notas[i]) {
                aux2 += 1;
            }
        }


        if (aux2 == 3) {
            System.out.println(" Sos un Stone Chad en crecimiento");
        }


        //algoritmo de ordenamiento burbuja  (ordena de mayor a menor)
        for (int i = 0; i < Notas.length - 1; i++) {
            for (int j = 0; j < Notas.length - 1 - i; j++) {
                if (Notas[j] < Notas[j + 1]) {
                    int temp = Notas[j];
                    Notas[j] = Notas[j + 1];
                    Notas[j + 1] = temp;
                }
            }
        }
        //muestra la lista de alumnos ordenados
        System.out.println("+++++++++lista ordenada+++++++++++++");

        for (int i = 0; i < Notas.length; i++) {
            System.out.println(Notas[i]);
        }
        System.out.println("+++++++++lista ordenada+++++++++++++");

        // suma el total de las notas

        int total = 0;
        for (int i = 0; i < Notas.length; i++) {
            total += Notas[i];
        }

        System.out.println("**********************************************************************************");

        // se evalua  la categoria del estudiante respecto a sus notas
        if (total < 250) {
            System.out.println(" eres un Normie total 😢");
        } else if (total >= 250 && total <= 349) {
            System.out.println("eres un Soft Chad");

        } else if (total > 0350 && total <= 449) {
            System.out.println("eres un Chad");

        } else System.out.println("eres un Stone Chad definitivo 💪");
        System.out.println("**********************************************************************************");

//*********************************************************
        int[][] Notas_alumnos = new int[4][5];
        int min = 10;
        int max = 20;
        int notasAlazar = 0;

        /* (Desafío final) Ranking entre varios alumnos
                Simulá una clase con 4 estudiantes, cada uno con sus 5 notas. Mostrá:
        /// PRE CARGA LA LISTA DE ESTUDIANTES
             */

        for (int i = 0; i < Notas_alumnos.length; i++) {

            for (int j = 0; j < Notas_alumnos[0].length; j++) {
                notasAlazar = (int) (Math.random() * (max - min + 1)) + min;
                Notas_alumnos[i][j] = (i * Notas_alumnos.length) + (j * notasAlazar);
            }

        }

        // saca el promedio
        for (int i = 0; i < Notas_alumnos.length; i++) {

            for (int j = 0; j < Notas_alumnos[0].length; j++) {
                notasAlazar = (int) (Math.random() * (max - min + 1)) + min;
                Notas_alumnos[i][j] = (i * Notas_alumnos.length) + (j * notasAlazar);
            }

        }


        /// MuESTRA LA LISTA DE ESTUDIANTES
        System.out.println("--------------------------------------------------------------------------------- ");

        System.out.println("muestra la lista de los estudiantes y sus respectivas notas ");
        Contador= 1;
        int contador2 = 1;

        for (int i = 0; i < Notas_alumnos.length; i++) {
            System.out.println("------------------------ nota del alumno:" + Contador+"-------------------------------");

            for (int j = 0; j < Notas_alumnos[0].length; j++) {
                System.out.println("EXAMEN:" + contador2 + "  NOTA " + Notas_alumnos[i][j]);
                contador2++;


            }

            contador2 = 1;
            Contador++;
        }
        //---------------------------------------------------------------------------------

        ////// aca hay un contador !!!!EEEEEEE
        //busca el alumno de la 3 prueba con la peor calificacion
        int result = Notas_alumnos[0][2];
        Contador=1;
        for (int i = 0; i < Notas_alumnos.length; i++) {

            for (int j = 0; j < Notas_alumnos[0].length; j++) {
                if (Notas_alumnos[i][2] < result) {
                    result = Notas_alumnos[i][2];
                    Contador++;
                }

            }

        }

        System.out.println("*****************************************************************************************");
        System.out.println("alumno : " + Contador + " " + " con la peor evaluacion  de : " + result );

        System.out.println("*****************************************************************************************");


        //----------------------------------------------------------------------------------
        // crea una lista con el promedio de alumnos
        int[] resumenNotas = new int[4];
        int nota1 = 0;
        for (int i = 0; i < Notas_alumnos.length; i++) {

            for (int j = 0; j < Notas_alumnos[0].length; j++) {
                nota1 += Notas_alumnos[i][j];
            }
            resumenNotas[i] = nota1;
            nota1 = 0;

        }
        Contador=1;
        for (int i = 0; i < resumenNotas.length; i++) {
            System.out.println("-----------------------------------------------------------");
            System.out.println("ALUMNO : "+Contador+" NOTA PROMEDIO : "+resumenNotas[i]);
            System.out.println("-----------------------------------------------------------");
            Contador++;
        }

        //------------------------------------------------------------------------
        //busca el alumno con el promedio mas alto
        int au = 0, au2 = 0;
        for (int i = 0; i < resumenNotas.length; i++) {
            if (au < resumenNotas[i]) {
                au = resumenNotas[i];
                au2 = i;
            }


        }
        au = au / 5;

        System.out.println("**********************************************************************************************");

        System.out.println("el alumno : " + au2 + " tiene el mejor promedio de : " + au);

//----------------------------------------------------------------------------------

//--------------------------------------------------------------------------------------------


        System.out.println("**********************************************************************************************");

        //***************************************************************************************
                    //promedia la desviacion de  la lista de los alumnos y muestra el menor desviado
            int desviacion1=0, desviacion2=0,desviacion3=0;
                    Contador =1;
            int resultado_desvi=0,contador_alum=1;
        for (int i = 0; i < Notas_alumnos.length; i++) {

            for (int j = 0; j < Notas_alumnos[0].length; j++) {
                desviacion1=resumenNotas[i]-Notas_alumnos[i][j];
                desviacion2+=desviacion1;


            }
            System.out.println("------------------------------------------------------------------------------------------------------------");
            System.out.println("la desviaciones absolutas"+" del alumno : "+contador_alum + " su desviacion fue: "+desviacion2);
             contador_alum++;
            resultado_desvi=desviacion2/5;
            System.out.println(" suma de las desviaciones absolutas es: " +resultado_desvi);
            System.out.println("------------------------------------------------------------------------------------------------------------");
            desviacion2=0;

           if (i==0)desviacion3=resultado_desvi;

            if (resultado_desvi<desviacion3){
                desviacion3=resultado_desvi;


                Contador++;
            }
        }
        System.out.println("**********************************************************************************************");

        System.out.println("el alumno "+Contador+" el el que tiene menor desviación promedio es:" +desviacion3);

    }

}

