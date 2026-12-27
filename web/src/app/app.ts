import { Component, signal } from '@angular/core';

interface Producto {
  nombre: string;
  stock: number;
}

@Component({
  selector: 'app-root',
  template: `
    <main>
      <h1>Inventario</h1>
      <input #nombre placeholder="Producto" />
      <input #stock type="number" placeholder="Stock" min="0" />
      <button (click)="agregar(nombre.value, stock.valueAsNumber); nombre.value = ''; stock.value = ''">
        Añadir
      </button>
      <ul>
        @for (p of productos(); track $index) {
          <li [class.bajo]="p.stock < 5">
            {{ p.nombre }}: {{ p.stock }} unidades
            <button (click)="borrar($index)">Borrar</button>
          </li>
        } @empty {
          <li>No hay productos todavía.</li>
        }
      </ul>
    </main>
  `,
  styles: `
    main { max-width: 500px; margin: 40px auto; font-family: sans-serif; }
    input, button { padding: 8px; margin-right: 6px; }
    li { margin: 8px 0; }
    .bajo { color: #c2410c; font-weight: bold; }
  `,
})
export class App {
  productos = signal<Producto[]>([
    { nombre: 'Tornillos', stock: 120 },
    { nombre: 'Guantes', stock: 3 },
  ]);

  agregar(nombre: string, stock: number) {
    if (!nombre.trim() || !(stock >= 0)) return;
    this.productos.update((lista) => [...lista, { nombre: nombre.trim(), stock }]);
  }

  borrar(indice: number) {
    this.productos.update((lista) => lista.filter((_, i) => i !== indice));
  }
}
