from termcolor import colored, cprint
import subprocess

corazon = colored("<3", "light_red", attrs=["italic"])
Dios = colored("Dios", "yellow")

def main():
    saludar()
    explicacion()
    
    while True:
        menu()
        seccion = input("    >")

        if seccion=="1":
            chiste_malo()
        elif seccion=="2":
            mono_teamo()
        elif seccion=="3":
            prosa()
        elif seccion=="4":
            cebra()
        elif seccion=="5":
            recuerdo()
        elif seccion=="6":
            versiculo()
        elif seccion=="q":
            break


def saludar():
    amor = colored("amooor", "red")
    saludo = f"""
    Hola {amor} :).
    Espero que disfrutes este regalito 
    que te hago con mucho cariño y sin
    dejar de imaginar tu sonrisita {corazon}


    AVISO!!! -> {colored("Este programa contiene chistes malos, ", "red", "on_white")}
                {colored("'poemas' de amor, recuerdos bonitos y ", "red", "on_white")}
                {colored("algún que otro giño a nuestras        ", "red", "on_white")}
                {colored("conversaciones.                       ", "red", "on_white")}

    """

    subprocess.run(["cmd", "/c", "cls"])
    print(saludo)
    pulsar_enter()

def explicacion():
    subprocess.run(["cmd", "/c", "cls"])
    lista = colored("Lista?", "green")
    print(f"""
    Te explico:
    Esto no es algo lineal por lo que
    no es necesario ver todo en orden,
    tienes total libertad de entrar en
    los apartados en el orden que desees.
    
    Saldrán varias opciones enumeradas,
    como el menú de inicio de un juego.
    Debes escribir el número del apartado 
    que desees en el cuadrado blanco y 
    luego pulsar ENTER.
    
    {lista}
    """)
    
    pulsar_enter()

def menu():
    te_amo = colored("Te amo", "magenta")
    signo1 = colored("¿","red")
    signo2 = colored("?","red")
    c = colored("C","dark_grey", attrs=["bold"])
    b = colored("b","dark_grey", attrs=["bold"])
    a = colored("a","dark_grey", attrs=["bold"])
    Rogeriana = colored("Rogeriana", "light_yellow")
    menu_texto = f"""
    Diario para Amelia.
     {colored("1 -", "blue")} Chiste malo de los míos
     {colored("2 -", "blue")} Un solo "{te_amo}"
     {colored("3 -", "blue")} Prosa {Rogeriana}
     {colored("4 -", "blue")} {c}e{b}r{a}
     {colored("5 -", "blue")} {signo1}Te acuerdas{signo2}
     {colored("6 -", "blue")} Versículo 📖
     {colored("q -", "blue")} Salir
    """

    subprocess.run(["cmd", "/c", "cls"])
    print(menu_texto)
    


def chiste_malo():
    afu = colored("Afuuuuuuuuuu", "light_blue")
    cede = colored("Sede de Desarrollo y Producción", "blue")
    inversionista = colored("Inversionista", "green")
    paola = colored("Paola", "yellow")
    signo1 = colored("(", "blue")
    signo2 = colored(")", "blue")
    
    chiste = f"""
    ¿Cuál es la honomatopella equivalente a 
    cuando tú soplas?
    Amelia: {afu}
    Roger: *Le encanta y se obseciona*
    
    Roger: 
        Tú, mi tuti, eres la
        {cede}
        de mis futuros 4 hijos, {Dios} es el
        CEO y yo soy el {inversionista} XD 
    Amelia dos semanas después: 
        {colored("FRESCO", "red")}
        {colored("ATREVIDO", "red")}
        {colored("Y FALTO DEL RESPETO", "red")}
        XDXDXDXDXD

    Amelia publica un estado de {paola}.
    Roger en corto: Por cosas como esa es
    que la gente piensa que eres su mamá
    🤣🤣🤣🤣🤣🤣
    
    {signo1}Acéptalo, si te pones vestido, 
    pintalavios, bolso y llevas a 
    {paola} a nosedonde, te camuflas 
    como su madre 😂{signo2}
    

    Espero que {Dios} te de todas las mañanas paciencias
    nuevas para que sigas soportando mis chistes 😄😚
    """

    subprocess.run(["cmd", "/c", "cls"])
    print(chiste)
    pulsar_enter()
    

def mono_teamo():
    for _ in range(1000): print(f"Te amo mi pomecita {corazon}", end=" - ")
    print()
    pulsar_enter()
    

def prosa():
    luna = colored("Luna", "magenta", attrs=["italic"])
    cosmos = colored("Cosmos", "cyan", attrs=["italic"])
    tus_palabras = colored("tus palabras", "green", attrs=["italic"])
    dialogo = colored("Diálogo", "blue", attrs=["italic"])

    pr = f"""
    El día que me tapen el cielo nocturno, tú 
    seguirás brillando como {luna} a mis ojos. 
    
    El día que me pongan escafandra, ya yo tendré
    en ti un {cosmos} que explorar, con hermosos
    brillos de nebulosa como son tus ojos bellos.
    
    El día que me den un catalejos, me pasaré
    una noche entera estudiando las constelaciones
    y patrones estelares que describen {tus_palabras}
    en cada charla de esas interminables.
    
    El día que te tenga al frente, sentiré que
    {Dios} le da un nuevo inicio a mi vida, y no 
    querré separarme de ti nunca más.
    
    Te amo, mi bella {luna}, mi profundo {cosmos},
    mi interminable {dialogo}, mi regalo de {Dios}.
    
          {colored("  __   __  ", "red")}
          {colored(" /  \_/  \ ", "red")}
          {colored("|         |", "red")}
          {colored(" \       / ", "red")}
          {colored("   \   /   ", "red")}
          {colored("     V     ", "red")}
          
                    -Con amor, Roger.
    """
    
    subprocess.run(["cmd", "/c", "cls"])
    print(pr)
    pulsar_enter()


def cebra():
    cebra_texto = """
    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
    ⣏⠑⢢⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡇⠉⠣⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
    ⢱⠀⠀⠈⢆⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⢳⠀⠙⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
    ⠈⡆⠀⠀⠈⣇⣀⣀⢠⠋⠑⣦⠛⠀⣿⠀⡇⠀⠘⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
    ⠀⢣⠀⠀⠀⠈⣇⠀⢸⡇⠀⠸⠀⠀⡟⡄⢣⠀⠀⡧⠤⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
    ⠀⠀⠣⡀⠀⠀⠘⡆⠀⠀⠀⠀⣀⡤⢷⣧⢸⠀⠀⠷⡄⢸⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀
    ⠀⠀⠀⡏⠀⠀⠀⠈⣆⠴⠚⠉⠁⠀⠈⠋⠉⠀⠀⠀⡌⢯⣉⠀⠙⢦⠀⠀⠀⠀⠀⠀⠀
    ⠀⠀⣸⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⡀⠀⣼⡇⠀⠠⠧⣄⠀⠀⠀⠀
    ⠀⠀⡇⠀⠀⣼⠃⣀⠀⠀⠀⣺⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⡎⠀⠀⢃⣄⠀⠀⡇⠀⠀⠀
    ⠀⠀⣇⠀⡰⡋⠀⡛⠀⠀⣸⠇⢀⣶⣶⠀⠀⢀⣀⠀⠀⠀⢇⠀⢰⡟⢱⢀⣔⣁⠀⠀⠀
    ⠀⠀⣇⢀⡾⠀⢰⠁⠀⢰⢟⠀⢸⢿⡿⠀⠀⠀⠈⠓⣤⠀⢸⡾⠃⠀⣰⣿⠀⠀⢹⠀⠀
    ⠀⠀⣇⣸⠃⠀⡎⠀⢀⡿⠃⠀⠈⠁⠀⠀⠀⠙⢢⢀⠀⠹⢾⠀⣀⣛⠏⠘⡄⢖⠃⠀⠀
    ⠀⠀⣸⠘⠀⠀⠃⠀⢰⠃⠀⠀⠀⠀⠀⠈⢻⣦⡀⠈⠑⣤⡜⡐⡒⠁⠀⠀⣳⠀⢳⠀⠀
    ⠀⡼⠓⠒⠒⠒⠒⢦⡀⠀⠀⠀⠀⠀⠀⠀⢀⣙⡦⠴⢚⣝⠇⠁⠀⠀⢀⣔⡇⢼⠀⠀⠀
    ⣞⢰⣶⠀⠀⣤⠀⠀⠙⢆⢀⡠⠴⠒⠊⠉⠉⠀⠀⠚⠋⠀⠀⠀⢀⣠⡞⠋⢣⢸⠀⠀⠀
    ⢇⠸⠿⠀⢸⣿⠀⠀⣠⣟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣤⣲⠟⠁⠀⠀⢱⡇⠀⠀
    ⠀⠳⢤⣀⣀⣀⡠⠞⠙⡆⠀⠀⠀⠀⠀⢀⣀⣀⢤⣔⡶⠟⠃⠁⠀⠀⠀⠀⢀⣿⠀⠀⠀
    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢘⠀⠀⠀⠀⠀⠉⠉⠉⠉⠀⠀⠀⠀⠀⠀⠀⢀⠠⢮⠏⡇⠀
    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣤⡞⣫⠕⠁⠀⣿⡀
    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠐⠛⠛⠋⠛⠉⠁⠀⠀⣠⣿⣵
    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠐⠶⠶⠭⠟⠋
    """
    
    subprocess.run(["cmd", "/c", "cls"])
    print(cebra_texto)
    cprint("\tAquí podemos apreciar una\n\tespléndida cebra ASCII", "blue")
    cprint("\tViste que bonita? :) Pero\n\tno tanto como tú jsjsjsj\n", "blue")
    pulsar_enter()
    

def recuerdo():
    xd = colored("XD", "green")
    prueba_dura = colored("prueba muy dura", "red", attrs=["dark"])
    salidas_contigo = colored("esas salidas contigo", "magenta")
    te_amo_mucho = colored("Te amo mucho mi cosita linda", "light_red")
    
    rec = f"""
    ¿Recuerdas cuando, en mi cumpleaños,
    salimos a caminar hasta la secundaria?
    
    Ese día me empapaste la camisa con 
    refresco {xd}, pero no solo eso. Recuerdo 
    que no paramos de hablar ni un segundo.
    
    En aquel momento estaba afrontando una
    {prueba_dura} (tú sabes cual), incluso a 
    veces despertaba pensando en que ojalá 
    la realidad reinducida por la lucidez solo 
    fuera parte de otro sueño muy pesado.
    
    Pero fueron {salidas_contigo} las que 
    pintan de color en mi mente aquella temporada.
    
    {te_amo_mucho}. Deseo que podamos 
    pintar nuevos recuerdos dados de la mano juntitos
    {corazon}
    """
    
    subprocess.run(["cmd", "/c", "cls"])
    print(rec)
    pulsar_enter()


def versiculo():
    num1 = colored("15", "blue")
    num2 = colored("16", "blue")
    num3 = colored("14", "blue")
    comilla = colored('"', "green")
    
    verso = f"""
    Cantares 1 :
    
    {num1} {comilla}He aquí tú eres hermosa, amiga
    mía;
    He aquí eres bella; tus ojos son como
    palomas.{comilla} Yo digo
    
    {num2} {comilla}He aquí que tú eres hermoso, amado
    mío, y dulce;
    Nuestro lecho es de flores.{comilla} Tú dices
    
    Cantares 2 :
    
    {num3} {comilla}Paloma mía que estás en los agujeros
    de la peña, en lo escondido de escarpados
    pajares.
    Muéstrame tu rostro, hazme oir tu voz;
    Porque dulce es la voz tuya, y hermoso tu 
    aspecto.{comilla}
    
    Te amo cusú, oro por que {Dios} no 
    deje de cuidarte {corazon}
    """
    
    subprocess.run(["cmd", "/c", "cls"])
    print(verso)
    pulsar_enter()
    

def pulsar_enter():
    print(colored("    (Pulsa ENTER)", "cyan"), end=" ")
    _ = input()



if __name__ == "__main__":
    main()