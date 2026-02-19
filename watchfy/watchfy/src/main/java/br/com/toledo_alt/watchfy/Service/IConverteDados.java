package br.com.toledo_alt.watchfy.Service;

public interface IConverteDados {

    <T> T  obterdados(String json,Class<T> classe);
}
