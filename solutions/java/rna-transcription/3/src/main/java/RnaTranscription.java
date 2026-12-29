class RnaTranscription {

    String transcribe(String dnaStrand) {
        StringBuilder builder =  new StringBuilder();
        for (char nucleotide: dnaStrand.toCharArray()) {
            builder.append(transcribeNucleotide(nucleotide));
        }
        return builder.toString();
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
