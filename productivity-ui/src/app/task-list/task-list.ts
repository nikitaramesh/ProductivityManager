import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { Task, TaskService } from '../services/task';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-task-list',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './task-list.html',
  styleUrl: './task-list.scss',
})
export class TaskList implements OnInit {
  tasks: Task[] = [];

  constructor(private taskService: TaskService, private cdr: ChangeDetectorRef) {}

  ngOnInit(): void {
    this.loadTasks();
  }

  loadTasks(): void {
    this.taskService.getAll().subscribe({
      next: (tasks) => {
        this.tasks = tasks;
        this.cdr.detectChanges(); //force Angular to notice update on initial load
      },
      error: (err) => console.error('Failed to load tasks', err)
    });
  }

  addTask(): void {
    const newTask: Task = { title: 'New Task', description: '', done: false };
    this.taskService.create(newTask).subscribe(() => this.loadTasks());
  }

  deleteTask(task: Task) {
    this.taskService.delete(task.id!).subscribe(() => this.loadTasks());
  }

  toggleDone(task: Task) {
    task.done = !task.done;
    this.taskService.update(task).subscribe();
  }

  startEdit(task: Task) {
    task._backup = {
      title: task.title,
      description: task.description,
      done: task.done
    };
    task.editing = true;
  }

  cancelEdit(task: Task) {
    if (task._backup) {
      task.title = task._backup.title;
      task.description = task._backup.description;
      task.done = task._backup.done;
    }

    task._backup = undefined;
    task.editing = false;
  }

  saveEdit(task: Task) {
    this.taskService.update(task).subscribe(updated => {
      task.title = updated.title;
      task.description = updated.description;
      task.done = updated.done;

      task._backup = undefined;
      task.editing = false;
    });
  }

  trackById(index: number, task: Task) {
    return task.id ?? index;
  }

  isTitleInvalid(task: Task) {
    return !task.title || task.title.trim().length < 3 || task.title.length > 100;
  }
}
