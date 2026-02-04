using System;
using System.Collections.Generic;
using Microsoft.EntityFrameworkCore;

namespace libraryTRAVEL.Models;

public partial class LibraryTravelDbContext : DbContext
{
    public LibraryTravelDbContext()
    {
    }

    public LibraryTravelDbContext(DbContextOptions<LibraryTravelDbContext> options)
        : base(options)
    {
    }

    public virtual DbSet<Autores> Autores { get; set; }

    public virtual DbSet<AutoresHasLibros> AutoresHasLibros { get; set; }

    public virtual DbSet<Editoriales> Editoriales { get; set; }

    public virtual DbSet<Libros> Libros { get; set; }

    protected override void OnConfiguring(DbContextOptionsBuilder optionsBuilder)
#warning To protect potentially sensitive information in your connection string, you should move it out of source code. You can avoid scaffolding the connection string by using the Name= syntax to read it from configuration - see https://go.microsoft.com/fwlink/?linkid=2131148. For more guidance on storing connection strings, see http://go.microsoft.com/fwlink/?LinkId=723263.
        => optionsBuilder.UseSqlServer("Server=DESKTOP-62B9CHO\\SQLEXPRESS;Database=libraryTravelDB;Trusted_Connection=true;MultipleActiveResultSets=true;");

    protected override void OnModelCreating(ModelBuilder modelBuilder)
    {
        modelBuilder.Entity<Autores>(entity =>
        {
            entity.HasKey(e => e.IdAutor);

            entity.ToTable("autores");

            entity.Property(e => e.IdAutor).HasColumnName("idAutor");
            entity.Property(e => e.Apellidos)
                .HasMaxLength(50)
                .IsUnicode(false)
                .HasColumnName("apellidos");
            entity.Property(e => e.Celular).HasColumnName("celular");
            entity.Property(e => e.Nombre)
                .HasMaxLength(50)
                .IsUnicode(false)
                .HasColumnName("nombre");
        });

        modelBuilder.Entity<AutoresHasLibros>(entity =>
        {
            entity
                .HasNoKey()
                .ToTable("autores_has_libros");

            entity.Property(e => e.AutoresId).HasColumnName("autores_id");
            entity.Property(e => e.LibrosId).HasColumnName("libros_id");

            entity.HasOne(d => d.Autores).WithMany()
                .HasForeignKey(d => d.AutoresId)
                .HasConstraintName("FK_AUTORES_LIBROS");

            entity.HasOne(d => d.Libros).WithMany()
                .HasForeignKey(d => d.LibrosId)
                .HasConstraintName("FK_LIBROS_AUTORES");
        });

        modelBuilder.Entity<Editoriales>(entity =>
        {
            entity.ToTable("editoriales");

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.Nombre)
                .HasMaxLength(50)
                .IsUnicode(false)
                .HasColumnName("nombre");
            entity.Property(e => e.Sede)
                .HasMaxLength(50)
                .IsUnicode(false)
                .HasColumnName("sede");
        });

        modelBuilder.Entity<Libros>(entity =>
        {
            entity.HasKey(e => e.Isbn);

            entity.ToTable("libros");

            entity.Property(e => e.Isbn).HasColumnName("ISBN");
            entity.Property(e => e.EditorialesId).HasColumnName("editoriales_id");
            entity.Property(e => e.NPaginas)
                .HasMaxLength(50)
                .IsUnicode(false)
                .HasColumnName("n_paginas");
            entity.Property(e => e.Sinopsis)
                .HasColumnType("text")
                .HasColumnName("sinopsis");
            entity.Property(e => e.Titulo)
                .HasMaxLength(50)
                .IsUnicode(false)
                .HasColumnName("titulo");

            entity.HasOne(d => d.Editoriales).WithMany(p => p.Libros)
                .HasForeignKey(d => d.EditorialesId)
                .HasConstraintName("FK_LIBROS_EDITORIAL");
        });

        OnModelCreatingPartial(modelBuilder);
    }

    partial void OnModelCreatingPartial(ModelBuilder modelBuilder);
}
