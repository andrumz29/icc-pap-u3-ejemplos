import threading

from hilo_proceso import HiloProceso



def main():
    print(f"Inicio: {threading.current_thread().name}")
    run_ejemplo2()


def run_ejemplo1():
        print("ejemplo1")
        hilo = HiloProceso("P-A")
        hilo.start()
        print("continua el hilo principal")


def run_ejemplo2():
    print("ejemplo 2")
    hilo_a = HiloProceso("P-A")
    hilo_b = HiloProceso("P-B")
    hilo_a.start()
    hilo_b.start()
    



if __name__ == "__main__":
    main()