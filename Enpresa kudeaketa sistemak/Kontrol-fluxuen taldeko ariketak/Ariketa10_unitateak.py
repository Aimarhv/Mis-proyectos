

distantzia = int(input("Idatzi distantzia zentimetrotan: "))

# 1 km = 100000 cm eta 1 m = 100 cm
km = distantzia // 100000
geratzen = distantzia % 100000   # km kendu ondoren geratzen dena
m = geratzen // 100
cm = geratzen % 100

# behar diren unitateak bakarrik gordetzen ditut zerrenda batean (0 direnak ez)
zatiak = []
if km > 0:
    zatiak.append(str(km) + " km")
if m > 0:
    zatiak.append(str(m) + " m")
if cm > 0:
    zatiak.append(str(cm) + " cm")

# zerrendan zenbat zati dauden arabera idazten dut
if len(zatiak) == 0:
    # distantzia 0 bada
    print("0 cm")
elif len(zatiak) == 1:
    print(zatiak[0])
else:
    # azkena izan ezik denak komekin, eta azkena "eta"-rekin
    print(", ".join(zatiak[:-1]) + " eta " + zatiak[-1])