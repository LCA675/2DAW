import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';

@Component({
  imports: [RouterOutlet],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('P1Angular-LauraCalle');

  //Utilizo signal para las variables para que angular pueda saber cuando cambian estos datos ya que son importantes
  puntosDragones = signal(0);
  puntosRobots = signal(0);

  sumaPuntosDragones() {
    this.puntosDragones.update((puntosDragones) => puntosDragones + 1);
  }

  sumaPuntosRobots() {
    this.puntosRobots.update((puntosRobots) => puntosRobots + 1);
  }

  reiniciarPartida(){
    this.puntosRobots.set(0);
    this.puntosDragones.set(0);
  }

}
