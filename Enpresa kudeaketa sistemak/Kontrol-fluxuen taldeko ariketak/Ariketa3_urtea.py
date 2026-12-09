
aurtengoa = int(input("Zein urtetan gaude? "))
urtea = int(input("Idatzi edozein urte: "))

# lehenengo aldea kalkulatzen dut
if urtea < aurtengoa:
    # iraganean dago
    aldea = aurtengoa - urtea
    # hobekuntza: urte bakarra bada singularrean idatzi
    if aldea == 1:
        print("Urte bat igaro da", urtea, "urtetik.")
    else:
        print(aldea, "urte igaro dira", urtea, "urtetik.")
elif urtea > aurtengoa:
    # etorkizunean dago
    aldea = urtea - aurtengoa
    if aldea == 1:
        print("Urte bat falta da", urtea, "urtera iristeko.")
    else:
        print(aldea, "urte falta dira", urtea, "urtera iristeko.")
else:
    # urte bera bada
    print("Hori aurtengo urtea da.")