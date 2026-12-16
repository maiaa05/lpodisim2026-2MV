package it.univaq.disim.oop.univaqsound.model;

@FunctionalInterface
public interface CriterioFiltro<T> {

	boolean verifica(T elemento);
}