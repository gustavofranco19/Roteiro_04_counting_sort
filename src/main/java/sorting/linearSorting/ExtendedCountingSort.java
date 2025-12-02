package sorting.linearSorting;

import sorting.AbstractSorting;

/**
 * Classe que implementa do Counting Sort vista em sala. Desta vez este
 * algoritmo deve satisfazer os seguitnes requisitos:
 * - Alocar o tamanho minimo possivel para o array de contadores (C)
 * - Ser capaz de ordenar arrays contendo numeros negativos
 */

public class ExtendedCountingSort extends AbstractSorting<Integer> {

	private Integer max(Integer[] array, int leftIndex, int rightIndex){
		Integer resp = array[leftIndex];
		for(int i = leftIndex + 1; i <= rightIndex; i ++){
			if(array[i].compareTo(resp) > 0){
				resp = array[i];
			}
		}
		return resp;
	}

	private Integer min(Integer[] array, int leftIndex, int rightIndex){
		Integer resp = array[leftIndex];
		for(int i = leftIndex + 1; i <= rightIndex; i ++){
			if(array[i].compareTo(resp) < 0){
				resp = array[i];
			}
		}
		return resp;
	}

	@Override
	public void sort(Integer[] array, int leftIndex, int rightIndex) {

		if (array != null && array.length > 0 && leftIndex >= 0 && 
			rightIndex < array.length && leftIndex <= rightIndex) {
			
			Integer max = max(array, leftIndex, rightIndex);
			Integer min = min(array, leftIndex, rightIndex);

			Integer[] cont = new Integer[max - min + 1];
			Integer[] aux = new Integer[rightIndex - leftIndex + 1];

			for(int i = 0; i < cont.length; i ++){
               cont[i] = 0;
           	}
           // contar frequencia dos elementos do array original
        	for(int j = leftIndex; j <= rightIndex; j ++){
               int valor = array[j];
               cont[valor - min] += 1;
           	}
           // acumulativo
			for(int i = 1; i < cont.length; i ++){
               cont[i] += cont[i - 1];
           	}
           // colocando elementos ordenados em auxiliar;
           	for(int j = rightIndex; j >= leftIndex; j --){
               int valor = array[j];
               aux[cont[valor - min] - 1] = valor;
               cont[valor - min] -= 1;
           	}
           // ordenando faixa de um array original
           	for(int i = 0; i < aux.length; i ++){
               array[leftIndex + i] = aux[i];
			}
		}
	}

}
