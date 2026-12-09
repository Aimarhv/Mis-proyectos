
urtea = int(input("Sartu urtea: "))

# 4ren multiploa, 100ena ez, edo 400ena bada
if (urtea % 4 == 0 and urtea % 100 != 0) or urtea % 400 == 0:
    print(f"{urtea} urte bisurtea da.")
else:
    print(f"{urtea} ez da urte bisurtea.")