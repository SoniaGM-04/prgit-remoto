# Prueba objetiva UP3: Diseño lógico (Modelo Relacional)

**Nombre y apellidos:** Sonia Garcia Merino  
**Evaluación:** RA6     
**Fecha:** 13/11/2026   
**Duración:** 16:00-19:05  
**Puntuación:** 10 puntos  
**Material permitido:** VSCodium    
**Material prohibido:** Apuntes, ejercicios resueltos, conexión a Internet.

## Instrucciones

- **Lee** todos los enunciados antes de empezar y pregunta las dudas de interpretación.
- Justifica las decisiones cuando el enunciado no determine una única solución.
- Al normalizar, indica tanto la 1FN como la 2FN y 3FN. Si ya se cumple alguna forma normal justifica por qué.
- Responde en este mismo archivo.

## 1. Diagrama E-R: Puerto deportivo — 1,25 puntos

A partir del siguiente diagrama E-R, pasa el diagrama a modelo relacional e indica la 1FN, la 2FN y la 3FN.

![Ejercicio 1](BBDD_UP3_PO_A_Ej1_Puerto_deportivo.png)

**Descripción de los campos:**

- **población**: pueblo/ciudad/villa o similar donde vive el socio. En el mundo no existen dos poblaciones con el mismo nombre.
- **provincia**: el nombre de la provincia donde se encuentra la población.
- **eslora**: longitud de un barco expresado en pies.
- **modelo**: nombre del modelo del barco.
- **marca**: nombre de la marca del barco atendiendo al modelo.

El resto de campos se sobreentienden.

### Modelo Relacional 

Barco (Matrícula, Nombre_Barco, Eslora, Modelo, Marca)  
    PK (Matrícula)

Amarre (Código, Muelle, Cuota_mensual)  
    PK (Código)

Socio (Nºsocio, Nombre_Socio, fecha_nacimiento, Edad, Población, Provincia, {telefonos}^n)  
    PK (Nºsocio)    
    Uni (Población)

Revisión (Nºrevisión, Matrícula, Fecha, Resultado)  
    PK (Nºrevisión, Matrícula)  
    FK (Matrícula) --->Barco (Matrícula)     

### 1FN
Barco (Matrícula, Nombre_Barco, Eslora, Modelo, Marca)  
    PK (Matrícula)

Amarre (Código, Muelle, Cuota_mensual)  
    PK (Código)

Socio (Nºsocio, Nombre_Socio, fecha_nacimiento, Edad, Población, Provincia)     
    PK (Nºsocio)    
    Uni (Población)

Números_teléfonos(Teléfonos, Nºsocio)   
    PK (Teléfonos)  
    FK (Nºsocio) ----> Socio (Nºsocio)

Revisión (Nºrevisión, Matrícula, Fecha, Resultado)  
    PK (Nºrevisión, Matrícula)  
    FK (Matrícula) --->Barco (Matrícula)  

### 2FN
Barco (Matrícula, Nombre_Barco, Eslora, Modelo, Marca)  
    PK (Matrícula)

Amarre (Código, Muelle, Cuota_mensual)  
    PK (Código)

Socio (Nºsocio, Nombre_Socio, fecha_nacimiento, Edad, Población, Provincia)     
    PK (Nºsocio)    
    Uni (Población)

Números_teléfonos(Teléfonos, Nºsocio)   
    PK (Teléfonos)  
    FK (Nºsocio) ----> Socio (Nºsocio)

Revisión (Nºrevisión, Matrícula, Fecha, Resultado)  
    PK (Nºrevisión, Matrícula)  
    FK (Matrícula) --->Barco (Matrícula)   

### 3FN
Barco (Matrícula, Nombre_Barco, Eslora, Modelo, Marca)  
    PK (Matrícula)  

Amarre (Código, Muelle, Cuota_mensual)  
    PK (Código) 

Socio (Nºsocio, Nombre_Socio, fecha_nacimiento, Provincia)  
    PK (Nºsocio)    
    Uni (Población) 

Cumpleaños(fecha_nacimiento, Edad)  
    PK (fecha_nacimiento)   
    FK (fecha_naimiento) -----> Socio(fecha_nacimiento) 

Hogar (Provincia, Población)    
    PK (Provincia)  
    FK (Provincia) -----> Socio (Provincia) 

Números_teléfonos(Teléfonos, Nºsocio)   
    PK (Teléfonos)  
    FK (Nºsocio) ----> Socio (Nºsocio)

Revisión (Nºrevisión, Matrícula, Fecha, Resultado)  
    PK (Nºrevisión, Matrícula)  
    FK (Matrícula) --->Barco (Matrícula) 

## 2. Diagrama E-R: Festival de teatro — 1,25 puntos

A partir del siguiente diagrama E-R, pasa el diagrama a modelo relacional e indica la 1FN, la 2FN y la 3FN.

![Ejercicio 2](BBDD_UP3_PO_A_Ej2_Festival_teatro.png)

**Descripción de los campos:**

- **autor**: creador de la obra, es la persona que la escribe, se exluyen las IAs en esta bd.
- **nacionalidad autor**: es la nacionalidad del autor.

El resto de campos se sobreentienden.

### Modelo Relacional 
Obra (Cód_Obra, Titulo, Autor, Nacionalidad_Autor)  
    PK (Cód_Obra)       

Adaptación (Cód_Obra)   
/* No le pongo más atributos porque no le veo sentido quitarle nada a "Obra" ya que todos los atributos de "Obra" tienen sentido para ambos conceptos (Menos autor según la descripción que se le da en el ejercicio)*/     
    PK (Cód_Obra)   
    FK (Cód_Obra) ----> Obra (Cód_Obra)

Sala (Cód_Sala, Nom_Sala, Aforo, {teléfonos}^n)     
    PK (Cód_Sala)

Companía (CIF, Nom_Companía, Ciudad)    
    PK (CIF)

Representación (Cód_Obra, Cód_Sala, CIF, fecha, Nºfunciones)    
    PK (Cód_Obra, Cód_Sala, CIF, fecha)     
    FK (Cód_Obra) ----> Obra (Cód_Obra)     
    FK (Cód_Sala) ----> Sala (Cód_Sala)     
    FK (CIF) ----> Compañía (CIF)

### 1FN
Obra (Cód_Obra, Titulo, Autor, Nacionalidad_Autor)  
    PK (Cód_Obra)   

Adaptación (Cód_Obra)   
    PK (Cód_Obra)   
    FK (Cód_Obra) ----> Obra (Cód_Obra)

Sala (Cód_Sala, Nom_Sala, Aforo)    
    PK (Cód_Sala)

Contacto_Sala (teléfonos)   
    PK (teléfonos)  

Companía (CIF, Nom_Companía, Ciudad)    
    PK (CIF)    

Representación (Cód_Obra, Cód_Sala, CIF, fecha, Nºfunciones)    
    PK (Cód_Obra, Cód_Sala, CIF, fecha)     
    FK (Cód_Obra) ----> Obra (Cód_Obra)     
    FK (Cód_Sala) ----> Sala (Cód_Sala)     
    FK (CIF) ----> Compañía (CIF)   

### 2FN
/*Ya está en 2FN*/  
Obra (Cód_Obra, Titulo, Autor, Nacionalidad_Autor)  
    PK (Cód_Obra)   

Adaptación (Cód_Obra)   
    PK (Cód_Obra)   
    FK (Cód_Obra) ----> Obra (Cód_Obra) 

Sala (Cód_Sala, Nom_Sala, Aforo)
    PK (Cód_Sala)

Contacto_Sala (teléfonos)
    PK (teléfonos)

Companía (CIF, Nom_Companía, Ciudad)
    PK (CIF)

Representación (Cód_Obra, Cód_Sala, CIF, fecha, Nºfunciones)    
    PK (Cód_Obra, Cód_Sala, CIF, fecha)     
    FK (Cód_Obra) ----> Obra (Cód_Obra)     
    FK (Cód_Sala) ----> Sala (Cód_Sala)     
    FK (CIF) ----> Compañía (CIF)   


### 3FN
Obra (Cód_Obra, Titulo, Autor)  
    PK (Cód_Obra)   
    FK (Autor) ----> Escritor (Autor)   

Escritor (Autor, Nacionalidad_Autor)    
    PK (Autor)  

Adaptación (Cód_Obra)   
    PK (Cód_Obra)   
    FK (Cód_Obra) ----> Obra (Cód_Obra) 

Sala (Cód_Sala, Nom_Sala, Aforo)    
    PK (Cód_Sala)   

Contacto_Sala (teléfonos)   
    PK (teléfonos)  

Companía (CIF, Nom_Companía, Ciudad)    
    PK (CIF)    

Representación (Cód_Obra, Cód_Sala, CIF, fecha, Nºfunciones)    
    PK (Cód_Obra, Cód_Sala, CIF, fecha)     
    FK (Cód_Obra) ----> Obra (Cód_Obra)     
    FK (Cód_Sala) ----> Sala (Cód_Sala)     
    FK (CIF) ----> Compañía (CIF)   


## 3. Relaciones: Banco — 1,75 puntos

Indica la 1FN, 2FN y 3FN del siguiente modelo relacional:

```text
Cliente(numcli, nif, nombre, dir, nom_ciudad, nom_prov, telf, {cuenta}ⁿ)
    PK(numcli)
    Uni(nif)

Cuenta(num_cuenta, tipo_c, saldo, {tarjeta}ⁿ)
    PK(num_cuenta)

Tarjeta(num_tarjeta, tipo_t, comisión, límite)
    PK(num_tarjeta)
```

**Descripción de los campos:**

- **cuenta**: cuentas del cliente. Un cliente puede tener varias y cada cuenta pertenece a un único cliente.
- **tarjeta**: tarjetas asociadas a la cuenta. Una cuenta puede tener varias y cada tarjeta pertenece a una única cuenta.
- **nom_ciudad**: ciudad del cliente. Cada ciudad pertenece a una única provincia (**nom_prov**).
- **comisión**: es la misma para todas las tarjetas de un mismo tipo.

El resto de campos se sobreentienden.

### 1FN
Cliente(numcli, nif, nombre, dir, nom_ciudad, nom_prov, telf)   
    PK(numcli)  
    Uni(nif)    

Cuenta(num_cuenta, tipo_c, saldo)   
    PK(num_cuenta)  

Tarjeta(num_tarjeta, tipo_t, comisión, límite)  
    PK(num_tarjeta) 

Transferencia(cuenta, tarjeta, numcli, num_cuenta, num_tarjeta)     
    PK (cuenta, tarjeta, numcli, num_cuenta, num_tarjeta)   
    FK (numcli) ----> Cliente (numcli)  
    FK (num_cuenta) ----> Cuenta (num_cuenta)   
    Fk (num_tarjeta) ----> Tarjeta (num_tarjeta)    


### 2FN
/*Ya está en 2FN*/
Cliente(numcli, nif, nombre, dir, nom_ciudad, nom_prov, telf)   
    PK(numcli)  
    Uni(nif)    

Cuenta(num_cuenta, tipo_c, saldo)   
    PK(num_cuenta)  

Tarjeta(num_tarjeta, tipo_t, comisión, límite)  
    PK(num_tarjeta) 

Transferencia(cuenta, tarjeta, numcli, num_cuenta, num_tarjeta)     
    PK (cuenta, tarjeta, numcli, num_cuenta, num_tarjeta)       
    FK (numcli) ----> Cliente (numcli)  
    FK (num_cuenta) ----> Cuenta (num_cuenta)   
    Fk (num_tarjeta) ----> Tarjeta (num_tarjeta)    


### 3FN
Cliente(numcli, nif, nombre, dir, nom_ciudad, nom_prov, telf)   
    PK(numcli)  
    Uni(nif)    

Cuenta(num_cuenta, tipo_c, saldo)   
    PK(num_cuenta)  

Tarjeta(num_tarjeta, tipo_t)    
    PK(num_tarjeta) 

Tipo_Tarjeta (tipo_t, comisión, límite) 
    PK (tipo_t)     
    FK (tipo_t) 

Transferencia(cuenta, tarjeta, numcli, num_cuenta, num_tarjeta)     
    PK (cuenta, tarjeta, numcli, num_cuenta, num_tarjeta)   
    FK (numcli) ----> Cliente (numcli)  
    FK (num_cuenta) ----> Cuenta (num_cuenta)   
    Fk (num_tarjeta) ----> Tarjeta (num_tarjeta)    


## 4. Relaciones: Clínica veterinaria — 1,75 puntos

Indica la 1FN, 2FN y 3FN del siguiente modelo relacional:

```text
Dueño(dni, nombre, apellidos, telefonos)
    PK(dni)

Mascota(chip, nombre, fecha_nac, edad, cod_especie, nom_especie, dni_dueño)
    PK(chip)
    Vnn(dni_dueño)
    FK(dni_dueño) → Dueño(dni)
    edad = Año_Actual – fecha_nac

Vacuna(cod_vacuna, nombre, cod_lab, nom_lab)
    PK(cod_vacuna)

Vacunación(chip, cod_vacuna, fecha, dosis, meses_refuerzo, num_colegiado, nom_veterinario)
    PK(chip, cod_vacuna, fecha)
    FK(chip) → Mascota(chip)
    FK(cod_vacuna) → Vacuna(cod_vacuna)
```

**Descripción de los campos:**

- **telefonos**: teléfonos de contacto del dueño. Un dueño puede tener varios.
- **cod_especie**: especie de la mascota (perro, gato, conejo...).
- **cod_lab**: laboratorio que fabrica la vacuna. Cada vacuna la fabrica un único laboratorio.
- **dosis**: número de dosis de esa vacuna que recibe la mascota en esa fecha.
- **meses_refuerzo**: meses que deben pasar hasta el refuerzo. Lo fija cada vacuna y es el mismo para todas las mascotas.
- **num_colegiado**: número de colegiado del veterinario que pone la vacuna.

El resto de campos se sobreentienden.

### 1FN

Dueño(dni, nombre, apellidos, telefonos)    
    PK(dni) 

Mascota(chip, nombre, fecha_nac, edad, cod_especie, nom_especie, dni_dueño)     
    PK(chip)    
    Vnn(dni_dueño)  
    FK(dni_dueño) → Dueño(dni)  
    edad = Año_Actual – fecha_nac   

Vacuna(cod_vacuna, nombre, cod_lab, nom_lab)    
    PK(cod_vacuna)  

Vacunación(chip, cod_vacuna, fecha, dosis, meses_refuerzo, num_colegiado, nom_veterinario)  
    PK(chip, cod_vacuna, fecha) 
    FK(chip) → Mascota(chip)    
    FK(cod_vacuna) → Vacuna(cod_vacuna) 

### 2FN
Dueño(dni, nombre, apellidos, telefonos)    
    PK(dni)

Mascota(chip, nombre, fecha_nac, edad, cod_especie, nom_especie, dni_dueño)     
    PK(chip)    
    Vnn(dni_dueño)  
    FK(dni_dueño) → Dueño(dni)  
    edad = Año_Actual – fecha_nac   

Vacuna(cod_vacuna, nombre, cod_lab, nom_lab)    
    PK(cod_vacuna)  

Vacunación(chip, cod_vacuna, fecha, dosis, meses_refuerzo, num_colegiado, nom_veterinario)  
    PK(chip, cod_vacuna, fecha) 
    FK(chip) → Mascota(chip)    
    FK(cod_vacuna) → Vacuna(cod_vacuna) 

### 3FN
Dueño(dni, nombre, apellidos, telefonos)    
    PK(dni)

Mascota(chip, nombre, fecha_nac, edad, cod_especie, nom_especie, dni_dueño)     
    PK(chip)    
    Vnn(dni_dueño)  
    FK(dni_dueño) → Dueño(dni)  
    edad = Año_Actual – fecha_nac   

Vacuna(cod_vacuna, nombre, cod_lab, nom_lab)    
    PK(cod_vacuna)  

Laboratorio (cod_lab, nomb_lab, cod_vacuna)     
    PK (cod_lab)    
    FK (cod_vacuna) ----> Vacuna (cod_vacuna)   

Vacunación(chip, cod_vacuna, fecha, dosis, meses_refuerzo)  
    PK(chip, cod_vacuna, fecha) 
    FK(chip) → Mascota(chip)    
    FK(cod_vacuna) → Vacuna(cod_vacuna) 

Veterinario (num_colegiado, nom_veterinario, fecha)     
    PK (num_colegiado)  
    FK (fecha) ----> Vacunación (fecha) 

## 5. Tabla: Cooperativa agrícola — 2,25 puntos

Dada esta tabla, indica su 1FN, 2FN y 3FN.

cooperativa(alb, fecha, codS, socio, telefonos, pueblo, comarca, (fruta, kg, €/kg, precio)ⁿ)

El resto de datos se pueden interpretar de la tabla. Únicamente tened en cuenta los datos de la tabla, NO supongáis casos que no esten en la tabla.

Alb. es Albarán
Cod.S es Código Socio

| Alb. | Fecha | Cod.S | Socio | Teléfonos | Pueblo | Comarca | Fruta | Kg | €/kg | Precio |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| 501 | 05/10 | S12 | Ferrer, Ana | 961110022 - 600123456 | Carlet | Ribera Alta | Pera | 300 | 0,50 | 150,00 |
| 501 | 05/10 | S12 | Ferrer, Ana | 961110022 - 600123456 | Carlet | Ribera Alta | Limón | 200 | 0,70 | 140,00 |
| 502 | 06/10 | S07 | Peris, Vicent | 962223344 | Alzira | Ribera Alta | Pera | 500 | 0,50 | 250,00 |
| 503 | 06/10 | S21 | Soler, Empar | 963334455 | Sagunto | Camp de Morvedre | Caqui | 400 | 0,60 | 240,00 |
| 503 | 06/10 | S21 | Soler, Empar | 963334455 | Sagunto | Camp de Morvedre | Limón | 150 | 0,70 | 105,00 |
| 503 | 06/10 | S21 | Soler, Empar | 963334455 | Sagunto | Camp de Morvedre | Uva | 100 | 1,20 | 120,00 |
| 504 | 08/10 | S12 | Ferrer, Ana | 961110022 - 600123456 | Carlet | Ribera Alta | Caqui | 250 | 0,60 | 150,00 |

### 1FN
cooperativa(alb, fecha, codS, socio, telefonos, pueblo, comarca, fruta)     
    PK (alb)

Producto (fruta, kg, €/kg, precio)  
    PK (fruta)  
    FK (fruta) ----> cooperativa (fruta)    

Contacto (telefonos, socio)     
    PK (telefonos)  
    FK (socio) ----> cooperativa (socio)

### 2FN
cooperativa(alb, fecha, codS, socio, telefonos, pueblo, comarca, fruta)     
    PK (alb)

Producto (fruta, kg, €/kg, precio)  
    PK (fruta)  
    FK (fruta) ----> cooperativa (fruta)

Contacto (telefonos, socio)     
    PK (telefonos)      
    FK (socio) ----> cooperativa (socio)

### 3FN
cooperativa(alb, fecha, codS, comarca, fruta)       
    PK (alb)

Producto (fruta, kg, €/kg, precio)  
    PK (fruta)  
    FK (fruta) ----> cooperativa (fruta)

Contacto (telefonos, socio)     
    PK (telefonos)      
    FK (socio) ----> cooperativa (socio)

Socios (codS, socio, telefonos)     
    PK (codS)       
    FK (codS) ----> cooperativa (codS)  

Lugar (comarca, pueblo)     
    PK (comarca)    
    FK (comarca) ----> cooperativa (comarca)    

/*El atributo "€/kg" depende de "kg" y de "precio", pero no se quitarlo de ahí, ya que veo innecesaria su aparición*/

## 6. Tabla: Registro de patrones — 1,75 puntos

Dada esta tabla, indica su 1FN, 2FN y 3FN. El sistema es ficticio y los nombres de los campos no aportan significado. La clave primaria y las dependencias funcionales se deben deducir solo a partir de los datos, que se consideran representativos de todo lo que puede almacenar la tabla. En `simbolos` cada valor separado por comas es un símbolo. La PK es compuesta por {patron, jeroglífico}

| patron | forma | simbolos | jeroglifico | reiki | desvio_izq | ventana_der |
| --- | --- | --- | --- | --- | --- | --- |
| A | alpha | Ω, Σ | was | tres | 5º4'35'' | 9/30/3100 |
| B | beta | Σ | ankh | veinticinco | 12º0'7'' | 7/13/3000 |
| B | beta | Σ | sekhem | tres | 12º0'7'' | 7/13/3000 |
| C | alpha | Δ, Ω, Φ | djed | veinticinco | 5º4'35'' | 1/2/2750 |
| C | alpha | Δ, Ω, Φ | sekhem | veinticinco | 5º4'35'' | 7/13/3000 |
| D | gamma | Σ | sekhem | veinticinco | 33º15'2'' | 7/13/3000 |
| E | delta | Σ | sekhem | tres | 12º0'7'' | 7/13/3000 |
| F | alpha | Ω, Σ | sekhem | tres | 5º4'35'' | 7/13/3000 |
| F | alpha | Ω, Σ | was | veinticinco | 5º4'35'' | 9/30/3100 |


### 1FN
Apruebame(Patrón, Jeroglífico, forma, sim, reiki, desvio_izq, ventana_der)     
    PK (Patrón, Jeroglífico)

EsmegmaDeBurro(sim, bol, os)
    PK (sim)

### 2FN
Apruebame(Patrón, Jeroglífico, forma, sim, reiki, desvio_izq, ventana_der)     
    PK (Patrón, Jeroglífico)

EsmegmaDeBurro(sim, bol, os)
    PK (sim)

### 3FN
Apruebame(Patrón, Jeroglífico, forma, sim, desvio_izq)     
    PK (Patrón)     
    FK (sim) ----> EsmegmaDeBurro(sim)      
    FK (Jeroglífico) ----> OyeEnserioYaApruebameVengaPlis(Jeroglífico)

EsmegmaDeBurro(sim, bol, os)  
    PK (sim)

OyeEnserioYaApruebameVengaPlis(Jeroglífico, reiki, ventada_der)     
    PK (Jeroglífico)