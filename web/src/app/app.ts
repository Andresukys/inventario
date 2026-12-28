import { HttpClient } from '@angular/common/http';
import { Component, inject, signal } from '@angular/core';

interface Producto {
  id: number;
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
        @for (p of productos(); track p.id) {
          <li [class.bajo]="p.stock < 5">
            {{ p.nombre }}: {{ p.stock }} unidades
            <button (click)="borrar(p.id)">Borrar</button>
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
  private http = inject(HttpClient);
  productos = signal<Producto[]>([]);

  constructor() {
    this.cargar();
  }

  cargar() {
    this.http.get<Producto[]>('/api/productos').subscribe((lista) => this.productos.set(lista));
  }

  agregar(nombre: string, stock: number) {
    if (!nombre.trim() || !(stock >= 0)) return;
    this.http
      .post('/api/productos', { nombre: nombre.trim(), stock })
      .subscribe(() => this.cargar());
  }

  borrar(id: number) {
    this.http.delete(`/api/productos/${id}`).subscribe(() => this.cargar());
  }
}
