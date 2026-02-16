import java.util.Scanner; //utilice el Scanner para poder ingresar una variable
public class Main {
    public static void main(String[] args) {
        Scanner hospital = new Scanner(System.in);
        //William
        String nombre,fecha;
        double promedio=0;
        int seg;
        int gasmn=0,gasci=0,gascm=0,gascan=0,gasle=0,gasvc=0,gasin=0,gasmf=0,gasca=0;
        int gasoi=0,gasga=0,gasna=0,gascu=0,gasc=0,gasse=0,gaspt=0,gasec=0,gaspr=0,gascir=0;
        int gasap=0,gascb=0;
        double gasdo=0,gashe=0,gasdi=0,gasdl=0,gasli=0,gasfr=0,gashu=0,gasmus=0,gasar=0;
        int der=0;
        int ped=0;
        int otocita=0;
        int ginecita=0;
        int opción3=0;
        int opción4=0;
        System.out.println("Bienvenido al Instituto Salvadoreño del Seguro Social (ISSS). ");
        System.out.println("Primero debe registrarse,porfavor llene los siguientes datos");
            System.out.println("Ingrese su nombre");
            nombre = hospital.nextLine();
                System.out.println("Ingrese su fecha de nacimiento (00/00/0000)");
                fecha = hospital.nextLine();
            do{ //Este do es para que se repita si ingresa números negativos en ese lugar
            System.out.println("Ingrese su número de seguro");
            seg = hospital.nextInt();
            hospital.nextLine();
            if(seg<0){ //Mostrará el error si ingresa un valor negativo
                System.out.println("Usted no puede ingresar datos negativos.");
            }
        }while(seg<0);
        System.out.println("Ya ingresado sus datos personales,a continuación se le mostrará el menú de especialicades.");
        int menu;
        menus: while(true) { //Esto es para que después de cada opción se devuelva al menú principal
            do {
                System.out.println("Elige una opción de los siguientes departamentos del hospital: " + "\n" +
                        "1. Dermatología." + "\n" + "2. Pedriatría" + "\n" + "3. Traumatología" + "\n" + "4. Gastroenterología" + "\n" + "5. Otorrinolaringología" +
                        "\n" + "6. Ginecología" + "\n" + "7. Factura del servicio médico"+"\n"+"8. Salir del programa");
                menu = hospital.nextInt();
                if (menu < 1 || menu > 8) {
                    System.out.println("Usted no ha seleccionado una opción del menú,porfavor intente de nuevo.");
                }
                switch (menu) {
                    case 1: //william

                        System.out.println("Usted ha elegido 'Dermatología',porfavor ingrese el motivo de la consulta.");
                        do { //Este do es por si ingresa un número que no está en el menú y se repite el menú para que escoja de nuevo.

                            System.out.println("El menú de opciones es: " + "\n" + "1. Molestias o dolores en la piel" + "\n" + "2. Manchas o bultos extraños en la piel" + "\n" +
                                    "3. Cirugía" + "\n" + "4. Dermatología cosmética" + "\n" + "5. Cáncer de piel"+"\n"+"6. Regresar al menú");
                            der = hospital.nextInt();
                            hospital.nextLine();
                            switch (der) { //Dependiendo de la opción que elija lo mandará al case correspondiente
                                case 1:
                                    System.out.println("Usted ha elegido 'Molestias en la piel'.");
                                    System.out.println("Para sus dolores o molestias en la piel le receto que tome difenhidramina, el cual tiene un costo aproximado de $2.15 dólares y tomar entre 10 y 50 mg cada 8 horas.");
                                    System.out.println("El precio de la consulta es de $40 dólares");
                                    System.out.println("Se le regresará al menú principal");
                                    gasdo = 45+2.15;
                                    break;
                                case 2:
                                    System.out.println("Usted ha elegido 'Manchas o bultos extraños en la piel'.");
                                    System.out.println("Para las manchas en su piel le receto aplicarse hidroquina 2 veces al día,el cual su precio ronda los $10 dólares. ");
                                    System.out.println("El precio de la consulta es de $40 dólares");
                                    System.out.println("Se le regresará al menú principal ");
                                    gasmn = 45+12;
                                    break;
                                case 3:
                                    System.out.println("Usted ha elegido 'Cirugia'.");
                                    System.out.println("Para la cirugía le recomiendo reposar entre 15 a 21 días después de la cirugía ya que tardará en curarse varios días.");
                                    System.out.println("El precio de la conlsulta es de $40 dólares y de la cirugía es de $6,000 dólares ");
                                    System.out.println("Se le regresará al menú principal ");
                                    gasci = 45+6000;
                                    break;
                                case 4:
                                    System.out.println("Usted ha elegido 'Dermatologia cosmetica'");
                                    System.out.println("Para quitarse puntos negros,espinillas o verse mejor esteticamente,le receto aplicarse ácido salicílico una vez al día durante 10 minutos,su precio ronda los $30 dólares.");
                                    System.out.println("El precio de la consulta es de $40 dólares");
                                    System.out.println("Se le regresará al menú principal ");
                                    gascm = 30+45;
                                    break;
                                case 5:
                                    System.out.println("Usted ha ingresado 'Cancer en la piel'.");
                                    System.out.println("Para tratar el cáncer de piel,será un proceso largo de quimioterapia de unos 3 a 6 meses y el costo sería de unos $11,000 dólares la sesión anual.");
                                    System.out.println("El precio de la consulta es de $40 dólares sin contar el costo de la quimioterapia.");
                                    System.out.println("Se le regresará al menú principal");
                                    gascan = 45+11000;
                                    break;
                                case 6:
                                    continue menus;//para regresar al menú por si ingreso por error un número en el menú principal

                            }
                            if (der < 1 || der > 6) { //Por si ingresa una opción que no está en el menú
                                System.out.println("Esa opción no está en el menú,intente de nuevo.");
                            }
                        } while (der < 1 || der > 6); //para repetir el menú si ingresa un valor que no está

                        break;
                        //Este es la opción 2 por si elige pediatría
                    case 2: //william

                        System.out.println("Usted ha elegido 'Pediatría',porfavor ingrese el motivo de la consulta.");
                        do { //Este do es por si ingresa un número que no está en el menú y se repite el menú para que escoja de nuevo.
                            System.out.println("El menú de opciones es: " + "\n" + "1. Infecciones" + "\n" + "2. Lesiones" + "\n" + "3. Vacunas para menores de edad" + "\n" + "4. Malformaciones" + "\n" +
                                    "5. Neoplasias malignas(cáncer)"+"\n"+"6. Regresar al menú");
                            ped = hospital.nextInt();
                            switch (ped) { //Dependiendo de la opción que elija lo mandará al case correspondiente.
                                case 1:
                                    System.out.println("Usted ha ingresado 'Infecciones'.");
                                    System.out.println("Para tratar una infección en la garganta o algo interno una acetaminofén o una ibuprofeno para aliviar el dolor,que cuestan $11 dólares aproximadamente.");
                                    System.out.println("El precio de la consulta es de $40 dólares");
                                    System.out.println("Se le regresará al menú principal");
                                     gasin = 40+11;
                                    break;
                                case 2:
                                    System.out.println("Usted ha ingresado 'Lesiones'.");
                                    System.out.println("Para una lesión lo enyesaremos durante 5 a 8 semanas y aquí se realiza de forma gratuita.");
                                    System.out.println("El precio de la consulta es de $40 dólares");
                                    System.out.println("Se le regresará al menú principal");
                                    gasle = 40;
                                    break;
                                case 3:
                                    System.out.println("Usted ha ingresado 'Vacunas para menores de edad'.");
                                    System.out.println("Para la inyección de vacunas solo se le cobrará la consulta,ya que es gratis para los niños.");
                                    System.out.println("El precio de la consulta es de $40 dólares");
                                    System.out.println("Se le regresará al menú principal ");
                                    gasvc = 40;
                                    break;
                                case 4:
                                    System.out.println("Usted ha ingresado 'Malformaciones'.");
                                    System.out.println("Para eliminar los tumores o masas que se forman en el niño,se opera y debe reposar entre 20 a 30 días,el costo es de $3,000.");
                                    System.out.println("El precio de la consulta es de $40 dólares");
                                    System.out.println("Se le regresará al menú principal");
                                     gasmf=40+3000;
                                    break;
                                case 5:
                                    System.out.println("Usted ha ingresado 'Neoplacias malignas'.");
                                    System.out.println("Dependiendo del tipo de cáncer la quimioterapia dura de entre 3 meses a 1 año y el costo anual rondaría los $5,000 y $11,000 dólares.");
                                    System.out.println("El precio de la consulta es de $40 dólares sin contar el precio de la quimioterapia.");
                                    System.out.println( "Se le regresará al menú principal ");
                                     gasca = 40+8000;
                                    break;
                                case 6:
                                    continue menus;//Para regresar al menú principal
                            }
                            if (ped < 1 || ped > 6) { //Por si ingresa un valor que no está en el menú
                                System.out.println("Esa opción no está en el menú,intente de nuevo.");
                            }


                        } while (ped < 1 || ped > 6); //Para repetir el menú por ingresar una opción que no está
                        break;
                    //Parte de Ángel Zaldaña
                    case 3:
                        do {

                            System.out.println("Usted ha elegido 'Traumatología', porfavor inngrese el motivo de su consulta.");
                            //Este es el sub menú de la opción 3
                            System.out.println("1. Dolor de articulaciones." + "\n" +
                                    "2. Dolor de muscular." + "\n" +
                                    "4. Hueso dislocado." + "\n" +
                                    "3. Fractura de hueso." + "\n" +
                                    "5. Esguinces de ligamentos." + "\n" + "6. Regresar al menú.");

                            //Opción ingresada
                            opción3 = hospital.nextInt();

                            //casos de las opciónes
                            switch (opción3) {
                                case 1:
                                    //Este es el submenú de 'Dolor de articulaciones' de 'Traumatologia'

                                    System.out.println("Ustede a elegido 'Dolor de articulaciones");
                                    System.out.println("El medico recomienda tomar 'TYLENOL' su precio es de $3.68");
                                    System.out.println("La consulta cuesta $40");
                                    System.out.println("Se le regresará al menú principal.");
                                    gasar = 40+3.68;

                                    break;
                                //Este es el submenú de 'Dolor muscular' de 'Traumatologia'
                                case 2:
                                    System.out.println("Ustede a elegido 'Dolor muscular'.");
                                    System.out.println("El medico recomienda tomar 'AINE' su precio es de $2.68");
                                    System.out.println("La consulta cuesta $40");
                                    System.out.println("Se le regresará al menú principal.");
                                    gasmus = 40+2.68;
                                    break;
                                //Este es el submenú de 'Hueso dislocado' de 'Traumatologia'
                                case 3:
                                    System.out.println("Ustede a elegido 'Hueso dislocado'.");
                                    System.out.println("El medico recomienda tomar 'AINE' su precio es de $2.68");
                                    System.out.println("La consulta cuesta $40");
                                    System.out.println("Se le regresará al menú principal.");
                                    gashu = 40+2.68;
                                    break;
                                //Este es el submenú de 'Fractura de hueso' de 'Traumatologia'
                                case 4:
                                    System.out.println("Ustede a elegido 'Fractura de hueso'.");
                                    System.out.println("El medico recomienda realizar una cirugia y tomar 'TYLENOL' su precio es de $3.68");
                                    System.out.println("La consulta cuesta $40");
                                    System.out.println("Se le regresará al menú principal.");
                                    gasfr = 40+3.68;
                                    break;
                                //Este es el submenú de 'Esguinses de ligamentos' de 'Traumatologia'
                                case 5:
                                    System.out.println("Ustede a elegido 'Esguinces de ligamentos'.");
                                    System.out.println("El medico recomienda tomar 'Advil' su precio es de $2.53");
                                    System.out.println("La consulta cuesta $40");
                                    System.out.println("Se le regresará al menú principal.");
                                    gasli = 40+2.53;
                                    break;
                                case 6:
                                    continue menus;//Para regresar al menú principal


                            }
                            if (opción3 < 1 || opción3 > 6) {

                                System.out.println("La opción no esta en el menu.");
                            }
                        }while(opción3<1||opción3>6); //para repetir el menú si ingresa un valor que no está
                        break;
                    case 4:
                        do {
                            System.out.println("Usted ha elegido 'Gastroenerología', porfavor inngrese el motivo de su consulta.");
                            //Este es el menu de la opción 4
                            System.out.println("1. Dolor estomacal." + "\n" +
                                    "2. Diarrea." + "\n" +
                                    "3. Cálculos biliares." + "\n" +
                                    "4. Heces color blanco." + "\n" +
                                    "5. Apendicitis." + "\n" + "6. Regresar al menú");

                            //Opción ingresada
                            opción4 = hospital.nextInt();

                            //casos de las opciónes
                            switch (opción4) {
                                //Este es el submenú de 'Dolor estomacal' de 'Gastroenterología'
                                case 1:
                                    System.out.println("Ustede a elegido 'Dolor estomacal'.");
                                    System.out.println("El medico recomienda tomar 'TYLENOL' su precio es de $3.68");
                                    System.out.println("La consulta cuesta $40");
                                    System.out.println("Se le regresará al menú principal ");
                                    gasdl = 40+3.68;
                                    break;
                                //Este es el submenú de 'Diarrea' de 'Gastroenterología'
                                case 2:
                                    System.out.println("Usted a elegido 'Diarrea'.");
                                    System.out.println("El medico recomienda tomar 'LOPERAMIDA' su precio es de $12.8");
                                    System.out.println("La consulta cuesta $40");
                                    System.out.println("Se le regresará al menú principal ");
                                    gasdi = 40+12.8;

                                    break;
                                //Este es el submenú de 'Calculos biliares' de 'Gastroenterología'
                                case 3:
                                    System.out.println("Ustede a elegido 'Cálculos biliares'.");
                                    System.out.println("La cirugia cuesta $4739");
                                    System.out.println("La consulta cuesta $40");
                                    System.out.println("Se le regresará al menú principal ");
                                    gascb = 40+4739;

                                    break;
                                //Este es el submenú de 'Heces color blanco' de 'Gastroenterología'
                                case 4:
                                    System.out.println("Ustede a elegido 'Heces color blanco'.");
                                    System.out.println("El medico recomienda tomar abtibioticos su precio es de $5.16");
                                    System.out.println("La consulta cuesta $40");
                                    System.out.println("Se le regresará al menú principal ");
                                    gashe = 40+5.16;

                                    break;
                                //Este es el submenú de 'Apendicitis' de 'Gastroenterología'
                                case 5:
                                    System.out.println("Ustede a elegido 'Apendicitis'.");
                                    System.out.println("La cirugia cuesta $2369");
                                    System.out.println("La consulta cuesta $40");
                                    System.out.println("Se le regresará al menú principal ");
                                    gasap = 40+2369;

                                    break;
                                case 6:
                                    continue menus;//Para regresar al menú principal


                            }
                            if (opción4 < 1 || opción4 > 6) {

                                System.out.println("La opción no esta en el menu.");
                            }
                        }while (opción4<1||opción4>6);  //para repetir el menú si ingresa un valor que no está
                        break;
                    //Este case es por si el usuario selecciona la opción de 'Otorrinolaringología'
                    case 5: //Rodrigo
                        do {

                            System.out.println("Usted ha elegido 'Otorrinolaringología', porfavor ingrese el motivo de la consulta." + "\n" +
                                    "1- Malestar de oido." + "\n" + "2- Malestar de garganta." + "\n" +
                                    "3- Malestar de nariz." + "\n" + "4- Malestar de cuello." + "\n" + "5- Cirugia." + "\n" + "6. Regresar al menú");
                            otocita = hospital.nextInt();
                            hospital.nextLine();
                            //Esta if es para el error de esta opción
                            if (otocita > 6 || otocita < 1) {
                                System.out.println("Esta opción no esta disponible.");
                            }
                            //Este else if es por si el usuario selecciona 'Malestar en el oido'
                            else if (otocita == 1) {
                                System.out.println("El médico le recomienda el uso de paracetamol de venta libre (Tylenol, otros) o ibuprofeno para el alivio del dolor." + "\n" + "Usa los medicamentos de acuerdo a las indicaciones en la etiqueta.");
                                System.out.println("El precio de la consulta es de $40 dólares");
                                System.out.println("Se le regresará al menú principal");
                                gasoi = 40 + 11;
                                //Este else if es por si el usuario selecciona 'Malestar de garganta'
                            } else if (otocita == 2) {
                                System.out.println("El médico le recomienda el uso de aerosoles para calmar el dolor (diclonina) (Cepacol)," + "\n" + "(fenol) (Chloraseptic). Analgésicos (paracetamol) (Tylenol), (ibuprofeno) (Advil, Motrin), (naproxeno) (Aleve),que cuestan $20 dólares.");
                                System.out.println("El precio de la consulta es de $40 dólares");
                                System.out.println("Se le regresará al menú principal");
                                gasga = 40 + 20;
                                //Este else if es por si el usuario selecciona 'Malestar de nariz'
                            } else if (otocita == 3) {
                                System.out.println("El médico le recomienda el uso de un aerosol nasal, gel o gotas para aliviar la congestión nasal." + "\n" + " Hay un tipo de aerosol descongestionante (como Afrin, Dristan o Neo-Synephrine) y un tipo esteroideo (como Nasacort).");
                                System.out.println("El precio de la consulta es de $40 dólares");
                                System.out.println("Se le regresará al menú principal");
                                gasna = 40 + 22;
                                //Este else if es por si el usuario selecciona 'Malestar de cuello'
                            } else if (otocita == 4) {
                                System.out.println("El médico le recomienda el uso de ibuprofeno (Advil, Motrin IB u otros), naproxeno sódico (Aleve) o acetaminofén (Tylenol u otros).");
                                System.out.println("El precio de la consulta es de $40 dólares");
                                System.out.println("Se le regresará al menú principal");
                                gascu = 40 + 20;
                                //Y este else if es por si el usuario selecciona 'Cirujia'
                            } else if (otocita == 5) {
                                System.out.println("Si desea operación de oido, los dias disponibles seran: Lunes y Martes." + "\n" + " Si desea operación de garganta, los dias disponibles son: Miercoles y Jueves." + "\n" + "Si desea operación de nariz, los dias disponibles son: Viernes y sabado." + "\n" +
                                        "Todas valen $1,000 dólares");
                                System.out.println("El precio de la consulta es de $40 dólares");
                                System.out.println("Se le regresará al menú principal");
                                gasc = 40 + 1000;
                            } else if (otocita == 6) {
                                continue menus;//Para regresar al menú principal

                            }
                        }while (otocita<1||otocita>6);  //para repetir el menú si ingresa un valor que no está
                        break;
                    //Este case es por si el usuario selecciona la opción de 'Ginecología'
                    case 6://Rodrigo
                        do {

                            System.out.println("Usted ha elegido 'Ginecología', porfavor ingrese el motivo de la consulta." + "\n" +
                                    "1- Dolor en los senos." + "\n" + "2- Dolor  en la parte intima." + "\n" +
                                    "3- Ecografía vaginal." + "\n" + "4- Prueba rutinaria." + "\n" + "5- Cirugia." + "\n" + "6. Regresar al menú");
                            ginecita = hospital.nextInt();
                            hospital.nextLine();
                            //Este if es para el error de este menú
                            if (ginecita > 6 || ginecita < 1) {
                                System.out.println("Esta opción no esta disponible.");
                            }
                            //Este else if es por si el usuario selecciona 'Dolor en los senos'
                            else if (ginecita == 1) {
                                System.out.println("El médico le recomienda el uso de analgésicos de venta libre, tales como acetaminofén (Tylenol u otros) o un medicamento antiinflamatorio no esteroide (AINE)," + "\n" + "como el ibuprofeno (Advil, Motrin IB u otros) a un costo de $25 dólares.");
                                System.out.println("El precio de la consulta es de $40 dólares");
                                System.out.println("Se le regresará al menú principal");
                                gasse = 40 + 25;
                            }
                            //Este else if es por si el usuario selecciona 'Dolor en la parte intima'
                            else if (ginecita == 2) {
                                System.out.println("El médico le recomienda el uso de tinidazol, secnidazol, clindamicina y metronidazol, a un precio de $15 dólares la caja.");
                                System.out.println("El precio de la consulta es de $40 dólares");
                                System.out.println("Se le regresará al menú principal");
                                gaspt = 40 + 15;
                            }
                            //Este else if es por si el usuario selecciona 'Ecografia vaginal'
                            else if (ginecita == 3) {
                                System.out.println("La revisión estaria disponible los dias: lunes, martes y jueves." + "\n" + "A un precio de $50 cada ecografía.");
                                System.out.println("El precio de la consulta es de $40 dólares");
                                System.out.println("Se le regresará al menú principal");
                                gasec = 40 + 50;
                            }
                            //Este else if es por si el usuario selecciona 'Prueba rutinaria'
                            else if (ginecita == 4) {
                                System.out.println("La prueba rutinaria estaria disponible los dias: miercoles y viernes,con un coste de $25 dólares cada prueba.");
                                System.out.println("El precio de la consulta es de $40 dólares");
                                System.out.println("Se le regresará al menú principal");
                                gaspr = 40 + 25;

                            }
                            //Este else es por si el usuario selecciona 'Cirugia'
                            else if (ginecita == 5) {
                                System.out.println("La cirujia estaria disponible los dias: lunes, viernes y domingo,con un precio de $700 dólares.");
                                System.out.println("El precio de la consulta es de $40 dólares");
                                gascir = 40 + 700;
                            } else if (ginecita==6) {
                                continue menus;//Para regresar al menú principal

                            }
                        }while (ginecita<1||ginecita>6);  //para repetir el menú si ingresa un valor que no está
                        break;
                    case 7: //Esto funciona para sacar un recibo de las consultas que el hizo,usando if porque solo puede elegir una opción de cada departamento.
                        // William
                        System.out.println("Antes de continuar,si desea cancelar el pedido ingrese 1 y si desea  continuar con el pedido ingrese 2");
                        int continuar = hospital.nextInt();
                        do {
                            if (continuar == 1) {
                                System.out.println("Usted eligió cancelar pedido,si desea terminar el programa ingrese 1 y si desea continuar con el pedido ingrese 2 ");
                                int cancelar = hospital.nextInt();
                                do {
                                    if (cancelar==1){
                                        System.out.println("Usted ha escogido realizar otro pedido,así que se le regresará al menú principal para que escoja otro pedido.");
                                        continue menus;
                                    } else if (cancelar==2) {
                                        System.out.println("Usted ha escogido terminar el programa,así que el programa finalizará."+"\n"+"Tenga un feliz día :D!");
                                        System.exit(0);
                                    } else if (cancelar < 1||cancelar>2) {
                                    }
                                }while(cancelar<1||cancelar>2);

                            }else if (continuar < 1 || continuar < 2) {
                                System.out.println("Esa no es una opción a elegir, porfavor intentelo de nuevo." + "\n" + "Si desea cancelar el pedido ingrese 1 y si continuar con el pedido ingrese 2");

                            }else if(continuar==2) {
                                System.out.println("Nombre: " + nombre + "\n" + "Fecha de nacimiento: " + fecha + "\n" + "Número de seguro: " + seg);
                                if (der == 1) {
                                    System.out.println("Ha elegido dolor y molestias en la piel: $40" + "\n" + "Precio del medicamento: $2.15");
                                } else if (der == 2) {
                                    System.out.println("Ha elegido manchas y bultos en la piel: $40" + "\n" + "Precio del medicamento: $10");
                                } else if (der == 3) {
                                    System.out.println("Ha elegido cirugía de la piel: $40" + "\n" + "Precio de la cirugía: $6,000");
                                } else if (der == 4) {
                                    System.out.println("Ha elegido dermatologia cosmética: $40" + "\n" + "Precio del medicamento: $30");
                                } else if (der == 5) {
                                    System.out.println("Ha elegido cáncer de piel: $40" + "\n" + "Precio de la quimioterapia: $11,000");
                                }
                                if (ped == 1) { //William
                                    System.out.println("Ha elegido infección(niños): $40" + "\n" + "Precio del medicamento: $11");
                                } else if (ped == 2) {
                                    System.out.println("Ha elegido lesión o fractura(niños): $40" + "\n" + "Precio del enyesado: gratis");
                                } else if (ped == 3) {
                                    System.out.println("Ha elegido control de vacunas para menores de edad: $40" + "\n" + "Precio de las vacunas: gratis");
                                } else if (ped == 4) {
                                    System.out.println("Ha elegido malformaciones o tumores(niños): $40" + "\n" + "Precio de la cirugía: $3,000");
                                } else if (ped == 5) {
                                    System.out.println("Ha elegido cáncer en cualquier parte del cuerpo(niños): $40" + "\n" + "Precio de la quimioterapia: $8,000");
                                }

                                if (opción3 == 1) { //angel
                                    System.out.println("Ha elegido dolor de articulaciones : $40 " + "\n" + "Precio del medicamento: $3.68.");
                                } else if (opción3 == 2) {
                                    System.out.println("Ha elegido dolor muscular : $40" + "\n" + "Precio del medicamento: $2.68.");
                                } else if (opción3 == 3) {
                                    System.out.println("Ha elegido hueso dislocado : $40" + "\n" + "Precio de la cirugía : $2.68. ");
                                } else if (opción3 == 4) {
                                    System.out.println("Ha elegido fractura de hueso : $40" + "\n" + "Precio del medicamento : $3.68.");
                                } else if (opción3 == 5) {
                                    System.out.println("Ha elgido esguinces de ligamentos : $40" + "\n" + "Precio de la cirugía : $2.53.");
                                }
                                if (opción4 == 1) { //Angel
                                    System.out.println("Ha elegido dolor estomacal : $40 " + "\n" + "Precio del medicamento: $3.68.");
                                } else if (opción4 == 2) {
                                    System.out.println("Ha elegido diarrea : $40" + "\n" + "Precio del medicamento: $12.80.");
                                } else if (opción4 == 3) {
                                    System.out.println("Ha elegido cálculos biliares : $40" + "\n" + "Precio de la cirugía : $4739. ");
                                } else if (opción4 == 4) {
                                    System.out.println("Ha elegido heces color blanco : $40" + "\n" + "Precio del medicamento : $5.16.");
                                } else if (opción4 == 5) {
                                    System.out.println("Ha elgido apendicitis : $40" + "\n" + "Precio de la cirugía : $2369.");
                                }

                                if (otocita == 1) { //rodrigo
                                    System.out.println("Ha elegido Malestar de oido: $40" + "\n" + "Precio del medicamento: $11");
                                } else if (otocita == 2) {
                                    System.out.println("Ha elegido malestar de garganta: $40" + "\n" + "Precio del medicamento: $20");
                                } else if (otocita == 3) {
                                    System.out.println("Ha elegido malestar de nariz: $40" + "\n" + "Precio del medicamento: $22");
                                } else if (otocita == 4) {
                                    System.out.println("Ha elegido malestar de cuello: $40" + "\n" + "Precio de la cirugía: $20");
                                } else if (otocita == 5) {
                                    System.out.println("Ha elegido cirugía de nariz,garganta,cuello u oido: $40" + "\n" + "Precio de la cirugía: $1,000");
                                }
                                if (ginecita == 1) { //rodrigo
                                    System.out.println("Ha elegido dolor de senos : $40" + "\n" + "Precio del medicamento: $25");
                                } else if (ginecita == 2) {
                                    System.out.println("Ha elegido dolor en la parte íntima: $40" + "\n" + "Precio del medicamento: $15");
                                } else if (ginecita == 3) {
                                    System.out.println("Ha elegido ecografía vaginal: $40" + "\n" + "Precio del medicamento: $50");
                                } else if (ginecita == 4) {
                                    System.out.println("Ha elegido prueba rutinaria(en la parte íntima): $40" + "\n" + "Precio por prueba: $25");
                                } else if (ginecita == 5) {
                                    System.out.println("Ha elegido cirugía en su parte íntima: $40" + "\n" + "Precio de la cirugía: $700");
                                }
                                //Esto es por si desea ver la factura sin haber ingresado ninguna consulta antes.
                                if (menu == 7 && (ped <= 0 || ped >= 6) && (der <= 0 || der >= 6) && (opción3 <= 0 || opción3 >= 6) && (opción4 <= 0 || opción4 >= 6) && (ginecita <= 0 || ginecita >= 6) && (otocita <= 0 || otocita >= 6)) {
                                    System.out.println("Usted no ha elegido ningún tipo de consulta,se le regresará al menú");
                                }
                            }
                        }while(continuar<1||continuar>2);
                         promedio = (gasap+gascb+gasc+gascan+gascir+gasca+gasci+gascm+gascu+gasec+gasin+gasga+gasle+gasmus+gasmf+gasmn+gasna+gasoi+gaspr+gaspt+gasse+gasvc+gasar+gasdi+gasdl+gasdo+gasfr+gashe+gashu+gasli);
                        System.out.println("Precio total a pagar: "+promedio);
                        System.exit(0); //Para finalizar el programa y que no se repita otra vez el menú principal
                        break;
                        //Si desea finalizar programa sin querer ni una sola consulta.
                    case 8: //william
                        System.out.println("Usted ha elegido salir del programa,tenga un lindo día :).");
                        System.exit(0); //Para finalizar el programa y que no se repita el menú principal
                        break;
                }

            } while ((menu > 8) || (menu < 1));
        }


    }
}
