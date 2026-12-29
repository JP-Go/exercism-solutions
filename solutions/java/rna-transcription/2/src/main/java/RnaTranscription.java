class RnaTranscription {

    String transcribe(String dnaStrand) {
        String transcribed =  "";
        for (char nucleotide: dnaStrand.toCharArray()) {
            transcribed += transcribeNucleotide(nucleotide);
        }
        return transcribed;
    }

    private char transcribeNucleotide(char nucleotide){
        switch (nucleotide) {
            case 'G':
                return 'C';
            case 'C':
                return 'G';
            case 'T':
                return 'A';
            case 'A':
                return 'U';
            default:
                throw new IllegalArgumentException("Invalid DNA Strand");
        }
    }
}
