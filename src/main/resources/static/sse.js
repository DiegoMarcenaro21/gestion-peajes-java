var urlRegistroSSE = null;


function primerSubmitFinalizado(){
    registrarSSE();
}

function registrarSSE(){

    if (urlRegistroSSE !== null) {
        
        const eventSource = new EventSource(urlRegistroSSE,{withCredentials: true });
               
        eventSource.onmessage = function (event) {

            json = JSON.parse(event.data); 
            procesarMensajeSSE(json); 
        };

        eventSource.onerror = function (event) {
            
            eventSource.close();
             try {
                conexionSSECerrada(event);

            } catch (e) {

                document.body.innerHTML = '';    
            }
            
            
        };
          
    }
}

function procesarMensajeSSE(mensaje){
        procesarResultadosSubmit(mensaje);
}
