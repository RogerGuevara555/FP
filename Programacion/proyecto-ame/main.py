from termcolor import colored
import subprocess

def main():
    saludar()
    explicacion()
    menu()


def saludar():
    amor = colored("amooor", "red")
    corazon = colored("<3", "red", attrs=["italic"])
    saludo = f"""
    Hola {amor} :).
    Espero que disfrutes este regalito que te hago con 
    mucho cariño y sin dejar de imaginar tu sonrisita {corazon}


AVISO!!! -> {colored("Este programa contiene chistes malos, ", "red", "on_white")}
            {colored("'poemas' de amor, recuerdos bonitos y ", "red", "on_white")}
            {colored("algún que otro secreto                ", "red", "on_white")}

    """

    subprocess.run(["cmd", "/c", "cls"])
    print(saludo)
    pulsar_enter()

def explicacion():
    subprocess.run(["cmd", "/c", "cls"])
    print("""
    Te explico:
    Esto no es algo lineal por lo que no es necesario ver todo en orden,
    tienes total libertad de entrar en los apartados en el orden que desees.
    
    Saldrán varias opciones enumeradas, como el menú de inicio de un juego. Debes escribir 
    el número del apartado que desees en el cuadrado blanco y luego pulsar ENTER.
    
    Lista?
    """)
    pulsar_enter()

def menu():
    te_amo = colored("Te amo", "magenta")
    signo1 = colored("¿","red")
    signo2 = colored("?","red")
    C = colored("C","dark_grey", attrs=["bold"])
    b = colored("b","dark_grey", attrs=["bold"])
    a = colored("a","dark_grey", attrs=["bold"])
    Rogeriana = colored("Rogeriana", "light_yellow")
    menu_texto = f"""
    Comencemos.
     {colored("1 -", "blue")} Chiste malo de los míos
     {colored("2 -", "blue")} Un solo "{te_amo}"
     {colored("3 -", "blue")} Prosa {Rogeriana}
     {colored("3 -", "blue")} {C}e{b}r{a}
     {colored("4 -", "blue")} {signo1}Te acuerdas{signo2}
    """

    subprocess.run(["cmd", "/c", "cls"])
    print(menu_texto)


def pulsar_enter():
    print(colored("    (Pulsa ENTER para continuar)", "cyan"), end=" ")
    _ = input()

main()