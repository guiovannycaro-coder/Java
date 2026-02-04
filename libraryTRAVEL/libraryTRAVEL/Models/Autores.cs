using System;
using System.Collections.Generic;

namespace libraryTRAVEL.Models;

public partial class Autores
{
    public int IdAutor { get; set; }

    public string? Nombre { get; set; }

    public string? Apellidos { get; set; }

    public int? Celular { get; set; }
}
