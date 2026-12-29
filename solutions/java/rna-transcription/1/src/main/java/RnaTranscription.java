class RnaTranscription {

    String transcribe(String dnaStrand) {
        String transcribed =  "";
        for (char nucleotide: dnaStrand.toCharArray()) {
            switch (nucleotide) {
                case 'G':
                    transcribed += 'C';
                    break;
                case 'C':
                    transcribed += 'G';
                    break;
                case 'T':
                    transcribed += 'A';
                    break;
                case 'A':
                    transcribed += 'U';
                    break;
                default:
                    throw new IllegalArgumentException("Invalid DNA Strand");
            }
        }
        return transcribed;
    }

}
