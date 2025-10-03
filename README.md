Práctica 2: Aplicación móvil básica---------------------------------------------------------------------------------------

El objetivo de esta práctica es implementar la persistencia de datos a través de SharedPreferences para guardar las preferencias del usuario. Específicamente, añadirán una funcionalidad que permita al usuario seleccionar y aplicar un tema visual (claro u oscuro) a la aplicación, asegurando que esta elección se mantenga entre diferentes sesiones de uso.

<img width="501" height="376" alt="image" src="https://github.com/user-attachments/assets/757cc192-eee9-457f-9a1a-a7e7a270c25a" />

Como se observa en la imagen la primera activitie tiene relación con la sonrisa, donde con una imagen animada mostrare a una niña que tiene una gran sonrisa y que le da la bienvenida al usuario a la aplicación, es una parte bastante llamativa ya que al momento de ingresar por primera vez se ve esta imagen acompañada de una pequeña animación de up para que sea más llamativa y linda a mi punto de vista.
ACTIVITY UNO
Como encabezado de esta primera pantalla se tiene el titulo de “Sonrisa” que hace alusión de lo que quiero demostrar en esta primera pantalla. En la parte inferior tengo el manejo de un menú que contiene 3 fragments. En este caso mi pantalla principal recibe el nombre de “Mira mi sonrisa”.

<img width="316" height="707" alt="image" src="https://github.com/user-attachments/assets/6fb90cf4-4a1f-4342-a86d-8a4ad1e5d04c" />

FRAGMENTS
Al seleccionar la segunda opción de mi menú de navegación que es “Cantidad de dientes” se puesta una imagen de como se ven los dientes desde un ángulo diferente, así mismo se le da a conocer al usuario sobre la cantidad de dientes que debería tener el ser humano.
Esta parte permite convivir un poco más con el usuario ya que se le hace la pregunta si el tiene todos sus dientes, en caso de que si entonces podrá seleccionar la checkbox y con el botón de confirmar se le mandara un mensaje felicitándolo por seguir conservando sus dientes.

<img width="318" height="707" alt="image" src="https://github.com/user-attachments/assets/fd05142d-7cae-453d-80b9-d9470e82a5c9" />

En caso contrario de que no seleccione la ckeckbox y lo confirme entonces se mostrara un mensaje de asombro y apoyo. Así mismo en la parte superior se muestra el titulo a lo que hace referencia en este fragment y el usuario conozca a donde se dirige.

<img width="313" height="707" alt="image" src="https://github.com/user-attachments/assets/e812ec6e-a03e-454f-9669-2494de90e8b3" />

Para nuestro ultimo fragment se hace uso de los videos que en esta cuestión es bastante importante e interactiva, ya que se complementa la información que ingrese anteriormente. También en esta sección el usuario podrá pausar, adelantar o atrasar el video si así lo desea. Para esto simplemente tiene que dar click sobre el video y se desplegaran estas opciones.

<img width="315" height="707" alt="image" src="https://github.com/user-attachments/assets/699a14d9-ba31-4d6a-8379-e02422ed0cee" />


Aquí se ve como se des pausa el video y se continua con la explicación.

<img width="317" height="707" alt="image" src="https://github.com/user-attachments/assets/3a008224-de59-4f3d-b19c-c73eb1bc9e30" />

Para el caso de adelantar o atrasar lo veremos como última parte para que se logre visualizar el funcionamiento correcto de este mismo.
Continuando con la navegación de la aplicación, el siguiente paso seria regresar a la imagen de la niña sonriente “Mira mi sonrisa”, ya que en esta parte al momento de presionar la sonrisa de la niña nos dirigirá a nuestra segunda activity. Es importante mencionar que para esta parte se mostrara una transición para ingresar al segundo activity.
ACTIVITY 2
Una vez que seguimos el procedimiento anterior entonces nos dirigirá a la sección “Tus dientes de cerca” donde el usuario podrá visualizar de forma detallada como es la estructura de un diente y cuales son las estructuras que lo conforman. En este caso se le mostrara al usuario una breve descripción de los que está visualizando.


<img width="318" height="707" alt="image" src="https://github.com/user-attachments/assets/a4eae8db-cd5c-40de-b5c3-1d3e86c80e4b" />

FRAGMENTS
En este caso se tienen tres fragments. El primero es la bienvenida que marca la transición de la Activity 1 a la Activity 2, el cual ya se mostró anteriormente en la pantalla. El segundo fragmento se centra en la estructura del diente, específicamente en el esmalte, la raíz y la base superior. Al igual que en la Activity anterior, se le preguntará al usuario si tenía conocimiento previo de cómo se veía su diente, fomentando así la interacción y la reflexión sobre el tema. Finalmente, el tercer fragmento servirá como cierre de la actividad, reforzando lo aprendido y ofreciendo un recurso adicional que facilite la comprensión de la información presentada.


<img width="319" height="707" alt="image" src="https://github.com/user-attachments/assets/6e2a0950-e961-464f-8d97-c6f63afa4e84" />

Al seleccionarlo, solo se verá reflejado en la checkbox; pero, en caso contrario, si esta no está seleccionada, se enviará un mensaje de sorpresa al usuario por no conocer esta información. De esta manera, se genera una interacción más dinámica, ya que no solo se valida la acción realizada, sino que también se motiva al usuario a prestar mayor atención al contenido presentado.

<img width="315" height="707" alt="image" src="https://github.com/user-attachments/assets/4e476821-2178-43a2-bcda-406d6e4f4400" />

Como último fragmento de esta segunda activity tenemos la inclusión del vídeo que muestra cómo se dividen las partes de los dientes, lo cual permite identificar de manera visual y sencilla cada sección: corona, cuello y raíz. Este recurso facilita la comprensión de su estructura y funciones, reforzando el aprendizaje con un apoyo audiovisual que hace más dinámico el tema.

<img width="341" height="757" alt="Captura de pantalla 2025-09-25 182717" src="https://github.com/user-attachments/assets/5ca04961-2949-4c44-b3a9-7fa756e4354e" />

ACTIVITY 3 
Al dar clic sobre el diente nos mandara de forma automatica a el activity 3 el cual tendra como imagen principal un diente que esta siendo atacado por las  bacterias , así como un mensaje que le informa al usario de lo que esta pasando.

<img width="352" height="786" alt="image" src="https://github.com/user-attachments/assets/df820ebc-c1f9-4cec-9a49-1e5ad0df1ccb" />

Al igual que las activities anteriores aqui tendremos tres fragments, en este caso la de bacterias que muestra la imagen anterior.
Luego tenemos el de la estructura donde se le pregunta al usario si sabe lo que provocan las caries, en caso de que el usuario seleccione la checkbox solo sera la forma de confirmar, pero si no la selecciona entonces se le mandara un mensaje donde se le de a conocer que es importante que conozca sobre esta informacion.

<img width="357" height="787" alt="image" src="https://github.com/user-attachments/assets/7bbfd58d-81b2-4404-8b9c-97c20da98000" />

Aqui vemos como selecciona la checkbox

<img width="356" height="793" alt="image" src="https://github.com/user-attachments/assets/43206a8b-881c-4f4a-9633-943e6ccb2cdd" />

Y aqui se ve como al momento de desactivar la checkbox le sale un mensaje al usuario informandole que es importante que tenga conocimiento de esto.

<img width="354" height="790" alt="image" src="https://github.com/user-attachments/assets/8b9ad537-88a4-44df-b7fc-966bb558e57a" />

Finalmente al momento de pasar al utlimo fragment le mostraremos un video al usuario para que se informe de manera más divertida.

<img width="353" height="790" alt="image" src="https://github.com/user-attachments/assets/500d826f-984d-4de0-84f7-bce665815c1f" />

Implementación de Temas con SharedPreferences-----------------------------------------------------------------------

En este caso para el funcionamiento de los temas osuros y claros lo primero que hice fue definir de los colores que tengo cual sería el indicado para el modo oscuro, ya que la parte clara ya la tenia definida.

<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/49db8c18-e61b-4205-bc0d-0140800de37a" />

Cuando ya tenia los colores definidos, entonces dentro de mi carpeta themes, tanto para mi archivo themes.xml como para themes.xml (night), defini los colores que ocuparia para mi modo oscuro.

<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/7aba6376-dbd3-442a-b96b-9bde54aead10" />

Y para themes.xml (night), tengo el siguiente codigo.

<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/11a1c98c-4aee-4aab-9603-be3f7c1a6685" />

De esta manera ya tengo definido los colores que quiero utilizar tanto para mi modo claro como oscuro.
El siguiente cambio que tengo que hacer es el lugar donde voy a colocar el Switch, que en mi caso sera en mi ActivityMain (el principal), pero en el fragement home.
Para esto dentro de mi fragment_home.xml de los elementos que ya tenia voy a aumentarel switch debajo de la imagen de la niña sonriente.

<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/794233d1-717e-453b-9e25-ce15f8e031cc" />

Al tener este elemento declarado dentro de mi fragment home. 

Entoces tendre declarar cual es el funcionamiento de mi switch, para esto me voy al codigo de mi HomeFragment.kt, donde primero obtengo un objeto SharedPreferences llamado "settings" para guardar configuraciones de la app, luego leo el valor que había guardado de "theme_mode" y ajusto el Switch para que refleje si actualmente estoy en modo oscuro.

Despues pongo un listener para que cuando yo cambie el Switch, si lo activo, el tema cambie a oscuro y si lo desactivo, vuelva a modo claro, y además guardo ese cambio en SharedPreferences para que se mantenga aunque cierre y vuelva a abrir la app.

<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/e5e5b257-cc1e-43a7-8d07-28cbd2d5e33b" />

En mi MainActivity, el cambio de tema ya lo implemente solo que no lo veo como modo oscuro a claro directamente, porque lo hago leyendo lo que guarde en SharedPreferences y aplicandolo al iniciar la app.

<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/c5709e72-83ea-47be-a007-5cb8a4984524" />

Entonces de esta manera ya me sale mi modo oscuro y claro. Los cambios en mis pantallas se ven de la siguiente manera.

Aqui se ve el modo oscuro ya aplicado. En este caso se ve mi pantalla principal que corresponde el Fragment home.

<img width="352" height="789" alt="image" src="https://github.com/user-attachments/assets/976519db-c9f4-4a38-9f54-e1a3efb74255" />

Para el segundo fragment se ve de esta manera sin contestar la pregunta.

<img width="348" height="784" alt="image" src="https://github.com/user-attachments/assets/2c5d2e98-47af-4676-b09f-caec8ed73513" />

Así se ve al confirmar la pregunta.

<img width="347" height="784" alt="image" src="https://github.com/user-attachments/assets/a328fc59-df03-4c80-b9ee-92140867c2ed" />

Para el tercer fragement que corresponde al video se ve de la siguiente manera.

<img width="354" height="785" alt="image" src="https://github.com/user-attachments/assets/61f80c79-e625-4d70-8325-a286944afc98" />

Para el segundo activity, primer fragment se ve de la siguiente manera.

<img width="350" height="792" alt="image" src="https://github.com/user-attachments/assets/a03a29a0-4cd5-46e0-8fde-af7f460d8cdd" />

Para el segundo fragment, contestando la pregunta.

<img width="350" height="785" alt="image" src="https://github.com/user-attachments/assets/2763ded6-cdac-41f4-9987-3eea15aba48b" />

Y sin contestar la pregunta.

<img width="349" height="780" alt="image" src="https://github.com/user-attachments/assets/1a308965-0dac-459f-a83d-44e4cb126cd6" />

Para el video se tiene esta forma de visualizarlo.

<img width="355" height="778" alt="image" src="https://github.com/user-attachments/assets/96d4bd8a-4c33-4651-8a49-b48e3716ab7e" />

Al seleccionar la imagen del diente nos dirige al tercera activity se ve de esta manera.

<img width="344" height="782" alt="image" src="https://github.com/user-attachments/assets/22ac0a52-4a36-48c0-b4a3-f2814ca0d685" />

Para el segundo fragment se tiene la pantalla en caso de que no conteste la pregunte.

<img width="343" height="786" alt="image" src="https://github.com/user-attachments/assets/99737ee4-050d-49ae-90c4-2ad2392c2b87" />

Al no quitar la checkbox tenemos.

<img width="353" height="785" alt="image" src="https://github.com/user-attachments/assets/fd6250e8-ed46-4f78-982a-102e94912d1e" />

Fianlemte la pantalla de video.

<img width="344" height="789" alt="image" src="https://github.com/user-attachments/assets/8fab1a10-fcb1-4d73-b56b-9ce7206adac9" />









