function mostrarSaludo(){
    alert("Hola,Bienvenido a mi practica");
}

function cambiarColor(){
    const colores=["red", "blue", "green", "yellow", "#eb2914","rgb(255, 17, 153)","rgb(70,50,100)"];// guardamos nuestros colores en el array llamado colores
    const aleatorio= Math.floor(Math.random()*colores.length);// en aleatorio guardamos el resultado de  crear un numero random entre el 0 y 1, que multplica
    //a la dimnesion del array colores y redondearlo hacia abajo con floor, asi agarramos un color del array dependiendo de el producto que nos haya salido.
    document.body.style.backgroundColor=colores[aleatorio];// usamos el body,cambiamos  el estilo de acuerdo a la "funcion".
}