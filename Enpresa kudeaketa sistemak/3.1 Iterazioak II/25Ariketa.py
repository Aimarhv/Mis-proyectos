jarraitu = "b"

# Erabiltzaileak jarraitzea nahi duen bitartean errepikatu
while jarraitu == "b" or jarraitu == "B":
    zenbakia = int(input("Sartu zenbaki oso bikoiti bat: "))

    # Zenbakia bikoitia den egiaztatu
    if zenbakia % 2 == 0:
        print(f"{zenbakia} bikoitia da.")
    else:
        print(f"Kontuz: {zenbakia} ez da bikoitia.")

    # Erantzun baliozkoa (b, B, e, E) jaso arte galdetu
    erantzuna = input("Beste zenbaki bat sartu nahi duzu? (b/e): ")
    while erantzuna not in ("b", "B", "e", "E"):
        print("Erantzun okerra. Idatzi 'b'/'B' edo 'e'/'E'.")
        erantzuna = input("Beste zenbaki bat sartu nahi duzu? (b/e): ")

    jarraitu = erantzuna

print("Programa amaitu da.")