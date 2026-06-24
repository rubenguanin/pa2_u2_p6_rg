import serial
import time

# 1. Configurar y abrir el puerto USB
# Recuerda cambiar 'COM3' por tu puerto real
PUERTO = 'COM3' 
BAUDIOS = 9600

try:
    print(f"Conectando a Arduino en el puerto {PUERTO}...")
    arduino = serial.Serial(PUERTO, BAUDIOS, timeout=1)
    time.sleep(2) # Pausa obligatoria: Arduino se reinicia al abrir el puerto
    print("¡Conexión establecida con éxito!")
    
    # 2. Ciclo de prueba interactivo por teclado
    while True:
        print("\n--- CONTROL DEL LED DE ARDUINO ---")
        opcion = input("Escribe '1' para encender, '0' para apagar (o 'salir'): ")
        
        if opcion == 'salir':
            break
        elif opcion == '1':
            # El prefijo 'b' convierte el texto a formato binario/bytes puros para el USB
            arduino.write(b'1') 
            print("Comando enviado: ENCENDER")
        elif opcion == '0':
            arduino.write(b'0')
            print("Comando enviado: APAGAR")
        else:
            print("Opción no válida. Intenta de nuevo.")

except Exception as e:
    print(f"Error crítico en la conexión: {e}")

finally:
    # 3. Cerrar el puerto siempre al terminar para evitar bloqueos en la PC
    if 'arduino' in locals() and arduino.is_open:
        arduino.close()
        print("\nHasta luego. Puerto serie cerrado de forma segura.")