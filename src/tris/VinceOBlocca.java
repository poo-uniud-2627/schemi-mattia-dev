// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie, in quest'ordine:
 * 1. una mossa che vince la partita;
 * 2. se non c'è, una mossa che vince un tris piccolo;
 * 3. se non c'è, una mossa che blocca: una casella dove l'avversario, se ci giocasse lui,
 *    vincerebbe quel tris piccolo;
 * 4. se non c'è, una mossa valida qualunque.
 * Se a un passo le mosse buone sono più di una, ne sceglie una qualunque.
 */

import griglia.Griglia;

public class VinceOBlocca implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        Segno mioSegno = partita.getTurno();
        Segno avversario = mioSegno.altro();

        Mossa vincePiccolo = null;
        Mossa blocca = null;
        Mossa valida = null;

        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(rg, cg, r, c)) {
                            Mossa mossa = new Mossa(rg, cg, r, c);
                            if (valida == null) {
                                valida = mossa;
                            }
                            if (vinceTrisPiccolo(partita, rg, cg, r, c, mioSegno)) {
                                if (vincePartita(partita, rg, cg, mioSegno)) {
                                    return mossa;
                                }
                                if (vincePiccolo == null) {
                                    vincePiccolo = mossa;
                                }
                            }
                            if (blocca == null && vinceTrisPiccolo(partita, rg, cg, r, c, avversario)) {
                                blocca = mossa;
                            }
                        }
                    }
                }
            }
        }

        if (vincePiccolo != null) return vincePiccolo;
        if (blocca != null) return blocca;
        return valida;
    }

    private boolean vinceTrisPiccolo(UltimateTris partita, int rg, int cg, int rMossa, int cMossa, Segno segno) {
        Griglia<Segno> copia = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno s = partita.get(rg, cg, r, c);
                if (s != null) {
                    copia.metti(r, c, s);
                }
            }
        }
        copia.metti(rMossa, cMossa, segno);
        return copia.tris() == segno;
    }

    private boolean vincePartita(UltimateTris partita, int rgMossa, int cgMossa, Segno segno) {
        Griglia<Segno> grandi = new Griglia<>(3, 3);
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                Segno v = partita.getVincitore(rg, cg);
                if (v != null) {
                    grandi.metti(rg, cg, v);
                }
            }
        }
        grandi.metti(rgMossa, cgMossa, segno);
        return grandi.tris() == segno;
    }
}

