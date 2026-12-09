import random

# Tartearen gutxieneko eta gehieneko balioak eskatu
gutxienekoa = int(input("Sartu gutxieneko balioa: "))
gehienekoa = int(input("Sartu gehieneko balioa: "))

# Gehienekoa gutxienekoa baino handiagoa dela egiaztatu
while gehienekoa <= gutxienekoa:
    print("Gehieneko balioak gutxienekoa baino handiagoa izan behar du.")
    gehienekoa = int(input("Sartu berriro gehieneko balioa: "))

print("Pentsatu zenbaki bat tarte horretan. Hasi gaitezen")

asmatuta = False
tranpa = False

# Ordenagailuak asmatu arte edo tranparik detektatu arte jarraitu
while not asmatuta and not tranpa:
    # Tartea hutsik geratu bada, erantzunak kontraesankorrak izan dira
    if gutxienekoa > gehienekoa:
        print("Tranpak egiten ari zara, erantzunak kontraesankorrak dira. Jokoa bertan behera.")
        tranpa = True
    else:
        # Uneko tartearen barruan ausazko proposamen bat egin
        proposamena = random.randint(gutxienekoa, gehienekoa)
        print(f"Nire proposamena: {proposamena}")
        pistak = input("Zure zenbakia 'handiagoa', 'txikiagoa' ala 'berdina' da? ").strip().lower()

        if pistak == "berdina":
            print(f"Asmatu dut, zure zenbakia {proposamena} zen.")
            asmatuta = True
        elif pistak == "handiagoa":
            # Gehieneko mugan bagaude, ezin da handiagoa izan (tranpa)
            if proposamena >= gehienekoa:
                print("Tranpak egiten ari zara! Ezin da handiagoa izan.")
                tranpa = True
            else:
                # Gutxieneko muga estutu proposamenaren gainetik
                gutxienekoa = proposamena + 1
        elif pistak == "txikiagoa":
            # Gutxieneko mugan bagaude, ezin da txikiagoa izan (tranpa)
            if proposamena <= gutxienekoa:
                print("Tranpak egiten ari zara! Ezin da txikiagoa izan.")
                tranpa = True
            else:
                # Gehieneko muga estutu proposamenaren azpitik
                gehienekoa = proposamena - 1
        else:
            print("Erantzun ez baliozkoa. Idatzi 'handiagoa', 'txikiagoa' edo 'berdina'.")