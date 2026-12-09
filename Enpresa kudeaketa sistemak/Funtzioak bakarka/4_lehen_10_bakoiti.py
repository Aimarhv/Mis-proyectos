def lehen_10_bakoiti():
    """Lehen 10 zenbaki bakoitien batura itzultzen du (1+3+5+...+19)."""
    batura = 0
    for i in range(10):
        batura += 2 * i + 1
    return batura


if __name__ == "__main__":
    print("Lehen 10 zenbaki bakoitien batura:", lehen_10_bakoiti())
