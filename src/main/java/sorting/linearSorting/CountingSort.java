package sorting.linearSorting;

import sorting.AbstractSorting;

/**
 * Classe que implementa a estratégia de Counting Sort vista em sala.
 *
 * Procure evitar desperdício de memória: AO INVÉS de alocar o array de contadores
 * com um tamanho arbitrariamente grande (por exemplo, com o maior valor de entrada possível),
 * aloque este array com o tamanho sendo o máximo inteiro presente no array a ser ordenado.
 *
 * Seu algoritmo deve assumir que o array de entrada nao possui numeros negativos,
 * ou seja, possui apenas numeros inteiros positivos e o zero.
 *
 */
public class CountingSort extends AbstractSorting<Integer> {

	private Integer max(Integer[] array, int leftIndex, int rightIndex){
		Integer resp = array[leftIndex];
		for(int i = leftIndex + 1; i <= rightIndex; i ++){
			if(array[i].compareTo(resp) > 0){
				resp = array[i];
			}
		}
		return resp;
	}

	@Override
	public void sort(Integer[] array, int leftIndex, int rightIndex) {
		
    	if (array != null && array.length > 0 && leftIndex >= 0 && 
			rightIndex < array.length && leftIndex <= rightIndex) {
			
			Integer k = max(array, leftIndex, rightIndex);
			Integer[] cont = new Integer[k + 1];
			Integer[] aux = new Integer[rightIndex - leftIndex + 1];

			for(int i = 0; i < cont.length; i ++){
               cont[i] = 0;
           	}
           // contar frequencia dos elementos do array original
        	for(int j = leftIndex; j <= rightIndex; j ++){
               int valor = array[j];
               cont[valor] += 1;
           	}
           // acumulativo
			for(int i = 1; i < cont.length; i ++){
               cont[i] += cont[i - 1];
           	}
           // colocando elementos ordenados em auxiliar;
           	for(int j = rightIndex; j >= leftIndex; j --){
               int valor = array[j];
               aux[cont[valor] - 1] = valor;
               cont[valor] -= 1;
           	}
           // ordenando faixa de um array original
           	for(int i = 0; i < aux.length; i ++){
               array[leftIndex + i] = aux[i];
           	}
		}
	}

}
